package com.transaction.risk_analyzer.business.dto;

/**
 * The output of the Risk-Analyzer service.
 * This will be published to the 'transactions-checked' topic.
 */
public record TransactionResult(
        String transactionId, // Must match the original ID from the Gateway
        String status,        // APPROVED, FLAGGED, or REJECTED
        String reason,        // Why the status was chosen
        Long processedAt      // Epoch timestamp of when the analysis finished
) {}
