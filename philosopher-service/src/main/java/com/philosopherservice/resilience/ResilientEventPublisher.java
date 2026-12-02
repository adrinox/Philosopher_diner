package com.philosopherservice.resilience;

import com.philosopherservice.models.PhilosopherEvent;
import com.philosopherservice.kafka.PhilosopherEventProducer;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;

import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Service
public class ResilientEventPublisher {

    private final PhilosopherEventProducer producer;
    private final CircuitBreakerRegistry registry;

    public ResilientEventPublisher(
            PhilosopherEventProducer producer,
            CircuitBreakerRegistry registry) {

        this.producer = producer;
        this.registry = registry;

        registry.circuitBreaker("philosopherEvents")
                .getEventPublisher()
                .onStateTransition(event ->
                        System.out.println(
                                "CIRCUIT BREAKER : " + event.getStateTransition()
                        )
                );
    }

    //@Retry(name = "philosopherEvents", fallbackMethod = "publishFallback")
    @CircuitBreaker(name = "philosopherEvents", fallbackMethod = "publishFallback")
    //@TimeLimiter(name = "philosopherEvents", fallbackMethod = "publishFallback")
    public CompletableFuture<PhilosopherEvent> publishEvent(PhilosopherEvent event) {

        System.out.println("Tentative d'appel au service Monitor...");

        return CompletableFuture.supplyAsync(() -> {

            // Test du TimeLimiter
            //simulateDelay();

            return event;

        }).thenCompose(e -> producer.publish(e).thenApply(result -> e));
    }

    private void simulateDelay() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    public CompletableFuture<PhilosopherEvent> publishFallback(
            PhilosopherEvent event, Throwable exception) {

        System.out.println("Fallback déclenché !");
        System.out.println("Erreur : " + exception.getMessage());

        return CompletableFuture.failedFuture(
                new RuntimeException("Impossible de publier l'événement dans Kafka.")
        );
    }
}