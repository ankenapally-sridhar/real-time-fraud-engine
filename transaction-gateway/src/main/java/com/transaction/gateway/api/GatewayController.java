package com.transaction.gateway.api;

import com.transaction.gateway.business.dto.TransactionEvent;
import com.transaction.gateway.business.dto.TransactionRequest;
import com.transaction.gateway.business.service.TransactionProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@Slf4j
public class GatewayController {

    private final TransactionProducerService producerService;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Mono<TransactionEvent> processTransaction(@Valid @RequestBody TransactionRequest request) {
        log.info("Received transaction request for user: {}", request.userId());

        // 1. Enrich the data (Generate Server-side fields)
        TransactionEvent event = new TransactionEvent(
                UUID.randomUUID().toString(),
                request.userId(),
                request.amount(),
                request.currency(),
                request.merchantId(),
                request.location(),
                System.currentTimeMillis()
        );

        // 2. Send to Kafka via Service
        return producerService.sendTransaction(event)
                .doOnSuccess(e -> log.info("Successfully queued transaction: {}", e.transactionId()))
                .doOnError(err -> log.error("Failed to queue transaction: {}", err.getMessage()));
    }
}