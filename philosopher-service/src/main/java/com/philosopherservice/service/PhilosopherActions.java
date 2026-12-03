package com.philosopherservice.service;

import com.philosopherservice.models.Philosopher;
import com.philosopherservice.models.PhilosopherEvent;
import com.philosopherservice.resilience.ResilientEventPublisher;

import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class PhilosopherActions {

    private final Philosopher philosopher;
    private final ResilientEventPublisher publisher;

    public PhilosopherActions(
            Philosopher philosopher,
            ResilientEventPublisher publisher) {

        this.philosopher = philosopher;
        this.publisher = publisher;
    }

    public synchronized PhilosopherEvent hungry() {
        return publish(philosopher.getHungry());
    }

    public synchronized PhilosopherEvent eat() {
        return publish(philosopher.eat());
    }

    public synchronized PhilosopherEvent finish() {
        return publish(philosopher.finishEating());
    }

    private PhilosopherEvent publish(PhilosopherEvent event) {
        try {
            return publisher.publishEvent(event)
                    .get(15, TimeUnit.SECONDS);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "Publication interrompue", e);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Échec de publication malgré la résilience", e);
        }
    }
}