package com.rikkei.ss11.b2;

import com.rikkei.ss11.b2.dto.TraceMetadata;
import com.rikkei.ss11.b2.service.LlmCostCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class LlmCostCalculatorTest {

    @Autowired
    private LlmCostCalculator costCalculator;

    @Test
    @DisplayName("LlmCostCalculator correctly calculates exact cost using BigDecimal with scale 8")
    void testExactCostCalculation() {
        TraceMetadata metadata = new TraceMetadata("USER_01", "SESS_01", "PRODUCTION", List.of("TEST"));
        Map<String, Object> result = costCalculator.calculatePreciseCost(metadata, 1000L, 1000L);

        assertNotNull(result);
        assertEquals("0.00075000", result.get("totalCostUSD"));
    }
}
