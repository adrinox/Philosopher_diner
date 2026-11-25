package com.philosopherservice.models;

public class PhilosopherEvent {
    private final int philosopherID;
    private final PhilosopherEventType eventType;
    private final long logicalTime;

    public PhilosopherEvent(int id, PhilosopherEventType eventType, long logicalTime) {
        this.philosopherID=id;
        this.eventType = eventType;
        this.logicalTime=logicalTime;
    }
    public int getPhilosopherID() {
        return philosopherID;
    }

    public PhilosopherEventType getEventType() {
        return eventType;
    }

    public long getLogicalTime() {
        return logicalTime;
    }

}
