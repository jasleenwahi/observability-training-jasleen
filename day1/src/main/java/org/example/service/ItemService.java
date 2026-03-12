package org.example.service;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.example.dto.ItemResponse;
import org.example.exception.SimulationException;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ItemService {

    private final Timer latency;
    private final Random random = new Random();

    public ItemService(MeterRegistry meterRegistry) {
        this.latency = meterRegistry.timer("item.latency");
    }

    public ItemResponse getItem(String itemId) {

        return latency.record(() -> {
            try {

                int delay = random.nextInt(3000);
                Thread.sleep(delay);

                // 30% chance of simulated failure
                if (random.nextDouble() < 0.3) {
                    throw new SimulationException("Simulated service failure");
                }

                return new ItemResponse(itemId, "SUCCESS", delay);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new SimulationException("Thread interrupted");
            }
        });
    }
}