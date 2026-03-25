package com.transaction.risk_analyzer.business.service;

import com.transaction.risk_analyzer.business.dto.TransactionEvent;
import com.transaction.risk_analyzer.data.dao.IRiskResultJpaDao;
import com.transaction.risk_analyzer.data.entity.RiskResultEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RiskEngineService {

    private final IRiskResultJpaDao riskResultJpaDao;

    @Autowired
    public RiskEngineService(IRiskResultJpaDao riskResultJpaDao) {
        this.riskResultJpaDao = riskResultJpaDao;
    }

    /**
     * Core business logic to determine if a transaction is safe.
     * In a professional setup, this would check against
     * blacklisted locations or user velocity limits.
     */
    public RiskResultEntity analyze(TransactionEvent event) {
        log.info("Processing risk rules for Transaction ID: {}", event.transactionId());
        String status = calculateRiskStatus(event);
        String reason = status.equals("APPROVED") ? "Transaction within safe limits" : "High value transaction flagged";
        RiskResultEntity entity = new RiskResultEntity(event.transactionId(), status, reason);
        return riskResultJpaDao.save(entity);
    }

    public String calculateRiskStatus(TransactionEvent event) {
        // Rule 1: High Value Check (Fintech Standard)
        // If amount is > 10,000 INR, flag for manual review
        if (event.amount() > 10000.0) {
            log.warn("High value transaction detected: {} {}", event.amount(), event.currency());
            return "FLAGGED";
        }

        // Rule 2: Location Risk (Simplified)
        if ("SUSPICIOUS_ZONE".equalsIgnoreCase(event.location())) {
            log.error("Transaction from high-risk location: {}", event.location());
            return "REJECTED";
        }

        // Default: Safe transaction
        return "APPROVED";
    }
}
