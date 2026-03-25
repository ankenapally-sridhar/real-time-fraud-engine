package com.transaction.risk_analyzer.business.dto;

public record TransactionEvent(
        String transactionId,
        String userId,
        Double amount,
        String currency,
        String merchantId,
        String location,
        Long timestamp
) {}
