package com.example.ruleengine.web;

import com.example.ruleengine.model.Transaction;
import com.example.ruleengine.service.RuleEngineService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class RuleController {
    private final RuleEngineService ruleEngineService;

    public RuleController(RuleEngineService ruleEngineService) {
        this.ruleEngineService = ruleEngineService;
    }

    @PostMapping("/rules")
    public ResponseEntity<List<String>> setRules(@RequestBody List<String> rules) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ruleEngineService.setRules(rules));
    }

    @GetMapping("/rules")
    public ResponseEntity<List<String>> getRules() {
        return ResponseEntity.ok(ruleEngineService.getRules());
    }

    @PostMapping("/evaluate")
    public ResponseEntity<List<Transaction>> evaluate(@RequestBody List<Transaction> transactions) {
        return ResponseEntity.ok(ruleEngineService.evaluate(transactions));
    }
}


