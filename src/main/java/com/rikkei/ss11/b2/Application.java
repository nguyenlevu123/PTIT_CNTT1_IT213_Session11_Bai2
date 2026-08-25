package com.rikkei.ss11.b2;

import com.rikkei.ss11.b2.dto.TraceMetadata;
import com.rikkei.ss11.b2.service.LlmCostCalculator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final LlmCostCalculator costCalculator;

    public Application(LlmCostCalculator costCalculator) {
        this.costCalculator = costCalculator;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   PRECISE FINANCIAL LLM COST CALCULATOR - BÀI 2 (SS11)");
        System.out.println("=================================================");

        TraceMetadata metadata = new TraceMetadata(
                "USER_BANK_99",
                "SESS_887766",
                "PROD",
                List.of("RikkeiPay", "LLM_COST")
        );

        Map<String, Object> result = costCalculator.calculatePreciseCost(metadata, 12500L, 4800L);
        result.forEach((k, v) -> System.out.println(" - " + k + ": " + v));
        System.out.println("=================================================");
    }
}
