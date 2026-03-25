package com.transaction.gateway.business.service;

import com.transaction.gateway.business.dto.TransactionEvent;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionProducerService {

    private final KafkaTemplate<String, TransactionEvent> kafkaTemplate;
    private final ObservationRegistry observationRegistry;

    public Mono<TransactionEvent> sendTransaction(TransactionEvent event) {
        // 1. Wrap the Future in a Mono
        return Mono.fromFuture(kafkaTemplate.send("transactions-raw", event.transactionId(), event))
                .doOnNext(result -> {
                    // THIS IS THE LOG YOU ARE MISSING
                    log.info("Transaction successfully sent to partition {} with offset {}",
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset());
                })
                .doOnError(err -> log.error("Kafka publish failed: {}", err.getMessage()))
                .thenReturn(event); // Return the event so the Controller can send it to the User
    }
}