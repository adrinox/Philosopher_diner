package com.example.monitorservice;

public class PhilosopherEvent {
    private int philospherId;
    private EventType eventType;
    private long timestamp;

    public int getPhilosopherId(){
        return philospherId;
    }

    public EventType getEventType(){
        return eventType;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
