package com.transaction.gateway.business.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TransactionRequest(
        @NotBlank(message = "User ID is required")
        String userId,

        @NotNull(message = "Amount cannot be null")
        @Min(value = 1, message = "Amount must be at least 1")
        Double amount,

        @NotBlank(message = "Currency is required")
        String currency,

        @NotBlank(message = "Merchant ID is required")
        String merchantId,

        @NotBlank(message = "Location is required")
        String location
) {}
