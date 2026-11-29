package com.example.monitorservice;

public class PhilosopherEvent {
    private int philosopherId;
    private EventType eventType;
    private long timestamp;

    public PhilosopherEvent(){
    }

    public int getPhilosopherId(){
        return philosopherId;
    }

    public EventType getEventType(){
        return eventType;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
