package com.philosopherservice;

import com.philosopherservice.models.Philosopher;
import com.philosopherservice.models.PhilosopherEvent;
import com.philosopherservice.resilience.ResilientEventPublisher;

import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/philosophers")
public class PhilosopherController {

    private final Philosopher philosopher;
    private final ResilientEventPublisher eventPublisher;

    public PhilosopherController(
            Philosopher philosopher,
            ResilientEventPublisher eventPublisher) {

        this.philosopher = philosopher;
        this.eventPublisher = eventPublisher;
    }

    @PostMapping("/hungry")
    public synchronized CompletableFuture<PhilosopherEvent> hungry() {

        PhilosopherEvent event = philosopher.getHungry();

        return eventPublisher.publishEvent(event);
    }

    @PostMapping("/eat")
    public synchronized CompletableFuture<PhilosopherEvent> eat() {

        PhilosopherEvent event = philosopher.eat();

        return eventPublisher.publishEvent(event);
    }

    @PostMapping("/finish")
    public synchronized CompletableFuture<PhilosopherEvent> finish() {

        PhilosopherEvent event = philosopher.finishEating();

        return eventPublisher.publishEvent(event);
    }
}