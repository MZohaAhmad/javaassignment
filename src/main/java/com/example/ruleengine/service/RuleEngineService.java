package com.example.ruleengine.service;

import com.example.ruleengine.model.Transaction;
import com.example.ruleengine.web.InvalidRuleException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.ParseException;
import org.springframework.expression.spel.SpelEvaluationException;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

@Service
public class RuleEngineService {
    private final List<String> rules = new CopyOnWriteArrayList<>();
    private final ExpressionParser parser = new SpelExpressionParser();

    public List<String> setRules(List<String> incomingRules) {
        if (incomingRules == null || incomingRules.isEmpty()) {
            throw new InvalidRuleException("Rules list must not be empty.");
        }

        List<String> normalized = new ArrayList<>();
        for (String rule : incomingRules) {
            if (rule == null || rule.trim().isEmpty()) {
                throw new InvalidRuleException("Rule must not be blank.");
            }
            try {
                parser.parseExpression(rule);
            } catch (ParseException ex) {
                throw new InvalidRuleException("Invalid rule syntax: " + rule, ex);
            }
            normalized.add(rule.trim());
        }

        rules.clear();
        rules.addAll(normalized);
        return Collections.unmodifiableList(rules);
    }

    public List<String> getRules() {
        return Collections.unmodifiableList(rules);
    }

    public List<Transaction> evaluate(List<Transaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return List.of();
        }
        if (rules.isEmpty()) {
            return List.of();
        }

        List<Transaction> matches = new ArrayList<>();
        for (Transaction transaction : transactions) {
            if (transaction == null) {
                continue;
            }
            if (matchesRule(transaction)) {
                matches.add(transaction);
            }
        }
        return matches;
    }

    private boolean matchesRule(Transaction transaction) {
        StandardEvaluationContext context = new StandardEvaluationContext(transaction);
        for (String rule : rules) {
            try {
                Expression expression = parser.parseExpression(rule);
                Boolean result = expression.getValue(context, Boolean.class);
                if (Boolean.TRUE.equals(result)) {
                    return true;
                }
            } catch (SpelEvaluationException ex) {
                throw new InvalidRuleException("Failed to evaluate rule: " + rule, ex);
            }
        }
        return false;
    }
}

