package com.example.monitorservice.models;

import java.util.ArrayList;
import java.util.List;

public class EventHistory {
    private List<StateHistoryEntry> events = new ArrayList<>();

    public void addEvent(PhilosopherEvent event){
        PhilosopherState state;
        switch (event.getEventType()) {
            case HUNGRY:
                state = PhilosopherState.HUNGRY;
                break;

            case EATING:
                state = PhilosopherState.EATING;
                break;

            case DONE:
                state = PhilosopherState.THINKING;
                break;
            default:
                throw new IllegalArgumentException("Événement inconnu");
        }

            StateHistoryEntry s = new StateHistoryEntry(event.getPhilosopherId(), state, event.getTimestamp());
        events.add(s);
    }

    public List<StateHistoryEntry> getHistory(){
        return events;
    }

}
