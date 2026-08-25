package com.rikkei.ss11.b2.service;

import com.rikkei.ss11.b2.dto.TraceMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

@Service
public class LlmCostCalculator {

    private static final Logger log = LoggerFactory.getLogger(LlmCostCalculator.class);

    // Single source of truth using String constructor for exact BigDecimal precision
    private static final BigDecimal COST_PER_1K_INPUT = new BigDecimal("0.00015000");
    private static final BigDecimal COST_PER_1K_OUTPUT = new BigDecimal("0.00060000");
    private static final BigDecimal THOUSAND = new BigDecimal("1000");

    public Map<String, Object> calculatePreciseCost(TraceMetadata metadata, long inputTokens, long outputTokens) {
        BigDecimal inputTokenCount = BigDecimal.valueOf(inputTokens);
        BigDecimal outputTokenCount = BigDecimal.valueOf(outputTokens);

        BigDecimal inputCost = inputTokenCount.divide(THOUSAND, 8, RoundingMode.HALF_UP).multiply(COST_PER_1K_INPUT);
        BigDecimal outputCost = outputTokenCount.divide(THOUSAND, 8, RoundingMode.HALF_UP).multiply(COST_PER_1K_OUTPUT);

        BigDecimal totalCostUSD = inputCost.add(outputCost).setScale(8, RoundingMode.HALF_UP);

        log.info("Calculating precise LLM cost for user={}, session={}", metadata.userId(), metadata.sessionId());
        log.info("Input Tokens: {}, Output Tokens: {}, Total Cost USD: ${}", inputTokens, outputTokens, totalCostUSD.toPlainString());

        return Map.of(
                "metadata", metadata,
                "inputTokens", inputTokens,
                "outputTokens", outputTokens,
                "totalTokens", inputTokens + outputTokens,
                "inputCostUSD", inputCost.setScale(8, RoundingMode.HALF_UP).toPlainString(),
                "outputCostUSD", outputCost.setScale(8, RoundingMode.HALF_UP).toPlainString(),
                "totalCostUSD", totalCostUSD.toPlainString()
        );
    }
}
