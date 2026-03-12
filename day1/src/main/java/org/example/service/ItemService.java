package org.example.service;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.example.dto.ItemResponse;
import org.example.exception.SimulationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ItemService {

    private static final Logger logger = LoggerFactory.getLogger(ItemService.class);

    private final Timer latency;
    private final Random random = new Random();

    public ItemService(MeterRegistry meterRegistry) {
        this.latency = meterRegistry.timer("item.latency");
    }

    public ItemResponse getItem(String itemId) {

        logger.info("Received request for itemId={}", itemId);

        return latency.record(() -> {
            try {

                int delay = random.nextInt(3000);
                logger.info("Simulating latency of {} ms for itemId={}", delay, itemId);
                Thread.sleep(delay);

                // 30% chance of simulated failure
                if (random.nextDouble() < 0.3) {
                    logger.error("Simulated failure for itemId={}", itemId);
                    throw new SimulationException("Simulated service failure");
                }

                logger.info("Successfully processed itemId={}", itemId);
                return new ItemResponse(itemId, "SUCCESS", delay);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Thread interrupted while processing itemId={}", itemId, e);
                throw new SimulationException("Thread interrupted");
            }
        });
    }
}