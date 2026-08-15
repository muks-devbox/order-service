package com.muks.order_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(@NotBlank String customerName,
                                 @NotBlank String product,
                                 @Positive int quantity) {
}
