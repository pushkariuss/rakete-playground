package ru.pushkariuss.rakete.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import ru.pushkariuss.rakete.controller.model.MockChargeRequest;
import ru.pushkariuss.rakete.controller.model.MockChargeResponse;
import ru.pushkariuss.rakete.controller.model.PaymentStatus;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentGatewayClient {

    private final RestClient userRestClient;

    @Retry(name = "payment-gateway-client", fallbackMethod = "chargeFallback")
    @CircuitBreaker(name = "payment-gateway-client")
    public MockChargeResponse charge(MockChargeRequest request) {
        final String charged = userRestClient.post()
                .uri("/mock/payments/charge")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toEntity(String.class)
                .getBody();
        if (charged!= null && charged.startsWith("Charged")) {
            return new MockChargeResponse(request.orderId(), PaymentStatus.PAID);
        }
        return new MockChargeResponse(request.orderId(), PaymentStatus.FAILED);
    }

    @SuppressWarnings("unused")
    private MockChargeResponse chargeFallback(MockChargeRequest request, HttpClientErrorException e) {
        log.warn("Failed to pay for order: {}", request.orderId(), e);
        return new MockChargeResponse(request.orderId(), PaymentStatus.FAILED);
    }
}
