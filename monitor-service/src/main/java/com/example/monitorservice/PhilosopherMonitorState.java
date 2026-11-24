package com.example.monitorservice;

public class PhilosopherMonitorState {
    private int philospherId;
    private PhilosopherState currentState;
    private long lastLogicalTimestamp;

    public void update(PhilosopherEvent event){

    }

    public PhilosopherState getCurrentState(){
        return currentState;
    }
}
