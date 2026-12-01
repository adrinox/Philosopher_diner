package com.philosopherservice.models;

public class LogicalClock {
    private long counter;

    public LogicalClock(long counter) {
        this.counter = counter;
    }

    public long tick() {
        counter++;
        return counter;
    }
    public long getCounter() {
        return counter;
    }
}
