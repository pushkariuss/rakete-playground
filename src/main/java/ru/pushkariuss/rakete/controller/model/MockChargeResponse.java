package ru.pushkariuss.rakete.controller.model;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record MockChargeResponse(@NotNull UUID orderId,
                                 @NotNull PaymentStatus status) {

}
