package com.transaction.risk_analyzer.business.service;

import com.transaction.risk_analyzer.business.dto.TransactionEvent;
import com.transaction.risk_analyzer.business.dto.TransactionResult;
import com.transaction.risk_analyzer.data.entity.RiskResultEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class KafkaService {

    private final RiskEngineService riskEngine;
    private final KafkaTemplate<String, TransactionResult> kafkaTemplate;

    /**
     * @KafkaListener uses the 'kafkaListenerContainerFactory' from our KafkaConfig.
     * This ensures the incoming Zipkin Trace ID is captured.
     */
    @KafkaListener(
            topics = "transactions-raw",
            groupId = "risk-analyzer-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(TransactionEvent event) {
        log.info("Received transaction for analysis: {} | User: {} | Amount: {}",
                event.transactionId(), event.userId(), event.amount());

        // 1. Perform Risk Analysis
        RiskResultEntity entity = riskEngine.analyze(event);
        String status = entity.getStatus();

        TransactionResult result = new TransactionResult(
                event.transactionId(),
                entity.getStatus(),
                entity.getReason(),
                System.currentTimeMillis()
        );

        // 2. Publish the result to the 'transactions-checked' topic
        // Our KafkaTemplate also has 'observationEnabled(true)', so Zipkin will trace this send.
        kafkaTemplate.send("transactions-checked", result.transactionId(), result)
                .whenComplete((res, ex) -> {
                    if (ex == null) {
                        log.info("Risk analysis published to Kafka. Status: {}", status);
                    } else {
                        log.error("Failed to publish risk analysis result", ex);
                    }
                });
    }

}
