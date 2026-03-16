package org.example.service;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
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
    private final Tracer tracer;

    public ItemService(MeterRegistry meterRegistry, Tracer tracer) {
        this.latency = meterRegistry.timer("item.latency");
        this.tracer = tracer;
    }

    public ItemResponse getItem(String itemId) {

        return latency.record(() -> {

            Span span = tracer.nextSpan().name("validateStock").start();

            try (Tracer.SpanInScope ws = tracer.withSpan(span)) {

                span.tag("item.id", itemId);

                int delay = random.nextInt(3000);
                logger.info("Processing item {}", itemId);

                Thread.sleep(delay);

                if (random.nextDouble() < 0.3) {
                    logger.error("Simulated failure for itemId={}", itemId);
                    throw new SimulationException("Simulated service failure");
                }

                return new ItemResponse(itemId, "SUCCESS", delay);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                span.error(e);
                logger.error("Thread interrupted while processing itemId={}", itemId, e);
                throw new SimulationException("Thread interrupted");

            } finally {
                span.end();
            }
        });
    }
}