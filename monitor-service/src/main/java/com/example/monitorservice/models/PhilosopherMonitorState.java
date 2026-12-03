package com.example.monitorservice.models;

public class PhilosopherMonitorState {
    private int philospherId;
    private PhilosopherState currentState;
    private long lastLogicalTimestamp;

    public void update(PhilosopherEvent event){
        switch(event.getEventType()){
            case HUNGRY :
                currentState = PhilosopherState.HUNGRY;
                break;
            case EATING:
                currentState = PhilosopherState.EATING;
                break;
            case DONE:
                currentState = PhilosopherState.THINKING;
                break;
        }
    }

    public PhilosopherState getCurrentState(){
        return currentState;
    }
}
