package ru.pushkariuss.rakete.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pushkariuss.rakete.controller.model.MockChargeRequest;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@RestController
@RequestMapping(path = "/mock/payments")
@RequiredArgsConstructor
public class MockPaymentsController {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal(10_000);
    private static final double FAILURE_PROBABILITY = 0.3;
    private static final double ERROR_500_PROBABILITY = 0.5;
    private static final long LONG_REQUEST_DURATION = 3000;
    private static final long LONG_REQUEST_DURATION_JITTER = 500;
    private static final BigDecimal FAILED_AMOUNT = new BigDecimal(777);

    @PostMapping(path = "/charge")
    public ResponseEntity<?> charge(@RequestBody @Valid MockChargeRequest request) throws Exception {
        final long start = System.currentTimeMillis();

        final BigDecimal amount = request.amount();
        final Long userId = request.userId();
        log.info("Got a charge request for order {} account {} and amount {} in thread {}",
                request.orderId(), userId, amount, Thread.currentThread());
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            return ResponseEntity.unprocessableContent().body("Not enough funds");
        }

        final boolean failure = amount.equals(FAILED_AMOUNT) || ThreadLocalRandom.current().nextDouble(1) <= FAILURE_PROBABILITY;
        if (failure) {
            final boolean error500 = userId == 3L || ThreadLocalRandom.current().nextDouble(1) <= ERROR_500_PROBABILITY;
            if (error500) {
                log.warn("Failed to charge order {} account {} at amount {} in thread {}",
                        request.orderId(), userId, amount, Thread.currentThread());
                return ResponseEntity.internalServerError().body("Failed to process charge request");
            } else {
                log.warn("A long wait occurred when charging order {} account {} at amount {} in thread {}",
                        request.orderId(), userId, amount, Thread.currentThread());
                final long sleepDuration = LONG_REQUEST_DURATION + ThreadLocalRandom.current().nextLong(LONG_REQUEST_DURATION_JITTER);
                Thread.sleep(sleepDuration);
            }
        }

        return ResponseEntity.ok("Charged. Time elapsed " + (System.currentTimeMillis() - start));
    }

}
