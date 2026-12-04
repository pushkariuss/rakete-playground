package ru.pushkariuss.rakete.controller.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record MockChargeRequest(@NotNull UUID orderId,
                               @NotNull Long userId,
                               @NotNull @Positive BigDecimal amount) {

}
