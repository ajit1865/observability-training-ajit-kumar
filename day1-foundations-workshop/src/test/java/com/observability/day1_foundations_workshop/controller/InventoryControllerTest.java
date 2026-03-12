package com.observability.day1_foundations_workshop.controller;

import io.micrometer.core.instrument.MeterRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
public class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MeterRegistry meterRegistry;

    @Test
    public void testGetItemMetrics() throws Exception {
        // Make 10 requests to generate some traffic (mix of success and error)
        for (int i = 0; i < 10; i++) {
            mockMvc.perform(get("/api/inventory/test-item-" + i));
        }

        // Verify that the custom metric is registered and has a count > 0
        double totalRequests = meterRegistry.get("inventory_requests_total").counters().stream()
                .mapToDouble(c -> c.count())
                .sum();
                
        assertTrue(totalRequests == 10, "Counter should be incremented exactly 10 times");
    }
}
