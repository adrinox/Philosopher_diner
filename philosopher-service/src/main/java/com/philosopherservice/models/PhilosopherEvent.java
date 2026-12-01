package com.philosopherservice.models;

public class PhilosopherEvent {
    private final int philosopherId;
    private final PhilosopherEventType eventType;
    private final long timestamp;

    public PhilosopherEvent(int id, PhilosopherEventType eventType, long timestamp) {
        this.philosopherId=id;
        this.eventType = eventType;
        this.timestamp=timestamp;
    }
    public int getPhilosopherId() {
        return philosopherId;
    }
    public PhilosopherEventType getEventType() {
        return eventType;
    }
    public long getTimestamp() {
        return timestamp;
    }

}
