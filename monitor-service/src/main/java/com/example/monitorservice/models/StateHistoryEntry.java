package com.example.monitorservice.models;

public class StateHistoryEntry {
    private int philosopherId;
    private PhilosopherState state;
    private long timestamp;

    public StateHistoryEntry(int philosopherId, PhilosopherState state, long timestamp){
        this.philosopherId = philosopherId;
        this.state = state;
        this.timestamp = timestamp;
    }

    public int getPhilosopherId() {
        return philosopherId;
    }

    public PhilosopherState getState() {
        return state;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
