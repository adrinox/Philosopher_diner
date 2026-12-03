package com.philosopherservice.resilience;

import com.philosopherservice.kafka.PhilosopherEventProducer;
import com.philosopherservice.models.PhilosopherEvent;

import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;

import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ResilientEventPublisher {

    private final PhilosopherEventProducer producer;

    public ResilientEventPublisher(
            PhilosopherEventProducer producer,
            CircuitBreakerRegistry registry) {

        this.producer = producer;

        registry.circuitBreaker("philosopherEvents")
                .getEventPublisher()
                .onStateTransition(event ->
                        System.out.println(
                                "CIRCUIT BREAKER : "
                                        + event.getStateTransition()
                        )
                );
    }

    @Retry(name = "philosopherEvents")
    @CircuitBreaker(name = "philosopherEvents")
    @TimeLimiter(name = "philosopherEvents")
    public CompletableFuture<PhilosopherEvent> publishEvent(
            PhilosopherEvent event) {

        return producer.publish(event)
                .thenApply(result -> event);
    }
}