package com.philosopherservice.models;

import java.awt.*;

public class Philosopher {
    private int id;
    private PhilosopherState state;
    private LogicalClock clock;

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

    public void setState(PhilosopherState state) {
        this.state = state;
    }
    public void setClock(LogicalClock clock) {
        this.clock = clock;
    }
}