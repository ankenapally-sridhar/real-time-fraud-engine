package com.transaction.gateway.business.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

public record TransactionEvent(
        String transactionId,
        String userId,
        Double amount,
        String currency,
        String merchantId,
        String location,
        long timestamp
) implements Serializable {}