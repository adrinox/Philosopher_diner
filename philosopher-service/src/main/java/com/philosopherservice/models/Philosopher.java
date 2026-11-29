package com.philosopherservice.models;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


public class Philosopher {
    private int id;
    private PhilosopherState state;
    private LogicalClock clock;
    private final RestTemplate restTemplate = new RestTemplate();

    public Philosopher(int id){
        this.id = id;
        this.state=PhilosopherState.THINKING;
        this.clock=new LogicalClock(0);
    }

    public int getId() {
        return id;
    }

    public LogicalClock getClock() {
    return clock;}

    public PhilosopherState getState() {
        return state;
    }

    public void think() {
        state = PhilosopherState.THINKING;
    }

    public void getHungry() {
        state = PhilosopherState.HUNGRY;
        emitEvent(PhilosopherEventType.HUNGRY);
    }

    public void eat() {
        state = PhilosopherState.EATING;
        emitEvent(PhilosopherEventType.EATING);
    }

    public void finishEating() {
        state = PhilosopherState.THINKING;
        emitEvent(PhilosopherEventType.DONE);
    }

    public void emitEvent(PhilosopherEventType type) {
        long timestamp = clock.tick();

        PhilosopherEvent event =
                new PhilosopherEvent(id, type, timestamp);

        restTemplate.postForObject(
                "http://localhost:8080/events",
                event,
                Void.class
        );
    }
}