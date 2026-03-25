package com.transaction.risk_analyzer.data.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "risk_results", indexes = {
        @Index(name = "idx_transaction_id", columnList = "transactionId")
})
@AllArgsConstructor
@Data
@NoArgsConstructor
public class RiskResultEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String transactionId;
    private String status; // APPROVED or FLAGGED
    private String reason;
    private LocalDateTime createdAt;

    public RiskResultEntity(String s, String status, String reason) {
        this.transactionId = s;
        this.status = status;
        this.reason = reason;
        this.createdAt = LocalDateTime.now();
    }
}
