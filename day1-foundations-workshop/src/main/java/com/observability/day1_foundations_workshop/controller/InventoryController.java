package com.observability.day1_foundations_workshop.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class InventoryController {

    private static final Logger logger = LoggerFactory.getLogger(InventoryController.class);
    private final MeterRegistry meterRegistry;
    private final Random random = new Random();

    public InventoryController(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @GetMapping("/api/inventory/{itemId}")
    public ResponseEntity<String> getItem(@PathVariable String itemId) {
        logger.info("Received request for item ID: {}", itemId);
        
        try {
            // Simulate random processing delay between 0 to 1000 ms
            int delay = random.nextInt(1000);
            logger.debug("Simulating processing delay of {} ms for item ID: {}", delay, itemId);
            Thread.sleep(delay);

            // Simulate random exception (e.g. 20% chance of failure)
            if (random.nextInt(100) < 20) {
                throw new RuntimeException("Simulated database connection failure for item ID: " + itemId);
            }

            logger.info("Successfully processed request for item ID: {}", itemId);
            
            // Increment success counter
            Counter.builder("inventory_requests_total")
                    .description("Total number of inventory requests")
                    .tag("status", "success")
                    .register(meterRegistry)
                    .increment();

            return ResponseEntity.ok("Item " + itemId + " details");

        } catch (Exception e) {
            logger.error("Error processing request for item ID: {}", itemId, e);
            
            // Increment error counter
            Counter.builder("inventory_requests_total")
                    .description("Total number of inventory requests")
                    .tag("status", "error")
                    .register(meterRegistry)
                    .increment();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving item " + itemId);
        }
    }
}
