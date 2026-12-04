package ru.pushkariuss.rakete.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.stereotype.Component;
import org.springframework.util.backoff.ExponentialBackOff;
import ru.pushkariuss.rakete.client.PaymentGatewayClient;
import ru.pushkariuss.rakete.controller.model.MockChargeRequest;
import ru.pushkariuss.rakete.controller.model.MockChargeResponse;
import ru.pushkariuss.rakete.model.OrderCreatedEvent;
import ru.pushkariuss.rakete.model.OrderStatus;
import ru.pushkariuss.rakete.controller.model.PaymentStatus;
import ru.pushkariuss.rakete.repository.DeduplicationStatus;
import ru.pushkariuss.rakete.repository.OrderEventsDeduplicationRepository;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderEventsListener {

    private final ObjectMapper objectMapper;
    private final OrderEventsDeduplicationRepository deduplicationRepository;
    private final OrdersService ordersService;
    private final PaymentGatewayClient paymentGatewayClient;

    @KafkaListener(topics = "${order.events.kafka.topic}")
    @RetryableTopic(backOff = @BackOff(delay = 3000L, multiplier = 3, jitter = 2000L), exclude = {JacksonException.class})
    public void onMessage(String payload) {
        final OrderCreatedEvent event = objectMapper.readValue(payload, OrderCreatedEvent.class);
        final UUID eventId = event.eventId();

        final DeduplicationStatus status = deduplicationRepository.getStatus(eventId);
        if (status == DeduplicationStatus.DONE) {
            log.info("Duplicate order event for id {}", eventId);
            return;
        }

        if (status == DeduplicationStatus.PROCESSING) {
            log.info("Order event for id {} is being processed by someone else or will be re-processed later", eventId);
            throw new RuntimeException("Event " + eventId + " being processed by someone else or will be reprocessed later");
        }

        final UUID orderId = event.orderId();
        try {
            log.info("Processing order event id {}, order {}", eventId, event.orderId());
            final MockChargeResponse response = paymentGatewayClient.charge(new MockChargeRequest(orderId, event.userId(), event.amount()));
            if (response.status() == PaymentStatus.PAID) {
                ordersService.markOrder(orderId, OrderStatus.PAID);
            } else {
                ordersService.markOrder(orderId, OrderStatus.CANCELLED);
            }
        } catch (Exception e) {
            log.warn("Failed to process payment for the order {}", orderId);
            deduplicationRepository.delete(eventId);
            throw e;
        }

        deduplicationRepository.setDone(eventId);
        log.info("Done processing order event id {}, order {}", eventId, event.orderId());

        ordersService.refreshOrderCache(orderId);
    }


    @DltHandler
    @SuppressWarnings("unused")
    public void onDeadLetter(String payload) {
        try {
            final OrderCreatedEvent event = objectMapper.readValue(payload, OrderCreatedEvent.class);
            final UUID eventId = event.eventId();
            final UUID orderId = event.orderId();
            log.error("A poisonous message {} arrived from DLT for order: {}. Marking it due for {}", eventId, orderId, OrderStatus.MANUAL_REVIEW);
            ordersService.markOrder(orderId, OrderStatus.MANUAL_REVIEW);
        } catch (Exception e) {
            log.error("Failed to process a poisonous message from DLT: {}", payload);
        }
    }

}
