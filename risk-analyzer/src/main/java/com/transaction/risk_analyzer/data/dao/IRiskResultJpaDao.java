package com.transaction.risk_analyzer.data.dao;

import com.transaction.risk_analyzer.data.entity.RiskResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IRiskResultJpaDao extends JpaRepository<RiskResultEntity, Long> {
    Optional<RiskResultEntity> findByTransactionId(String transactionId);
}