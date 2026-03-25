package com.transaction.risk_analyzer.api;

import com.transaction.risk_analyzer.data.dao.IRiskResultJpaDao;
import com.transaction.risk_analyzer.data.entity.RiskResultEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/risk-results")
public class RiskResultController {
    private final IRiskResultJpaDao iRiskResultJpaDao;

    @Autowired
    public RiskResultController(IRiskResultJpaDao iRiskResultJpaDao) {
        this.iRiskResultJpaDao = iRiskResultJpaDao;
    }

    @GetMapping
    public List<RiskResultEntity> getAllResults() {
        return iRiskResultJpaDao.findAll();
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<RiskResultEntity> getByTxnId(@PathVariable String transactionId) {
        return iRiskResultJpaDao.findByTransactionId(transactionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
