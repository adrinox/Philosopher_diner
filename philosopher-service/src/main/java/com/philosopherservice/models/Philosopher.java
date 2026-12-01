package com.philosopherservice.models;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


public class Philosopher {
    private final int id;
    private PhilosopherState state;
    private final LogicalClock clock;

    public Philosopher(int id) {
        this.id = id;
        this.state = PhilosopherState.THINKING;
        this.clock = new LogicalClock(0);
    }

    public int getId() {
        return id;
    }

    public LogicalClock getClock() {
        return clock;
    }

    public PhilosopherState getState() {
        return state;
    }

    public void think() {
        state = PhilosopherState.THINKING;
    }

    public PhilosopherEvent getHungry() {
        state = PhilosopherState.HUNGRY;
        return createEvent(PhilosopherEventType.HUNGRY);
    }

    public PhilosopherEvent eat() {
        state = PhilosopherState.EATING;
        return createEvent(PhilosopherEventType.EATING);
    }

    public PhilosopherEvent finishEating() {
        state = PhilosopherState.THINKING;
        return createEvent(PhilosopherEventType.DONE);
    }

    private PhilosopherEvent createEvent(PhilosopherEventType type) {
        long timestamp = clock.tick();

        return new PhilosopherEvent(id, type, timestamp);
    }
}