package com.example.monitorservice.models;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MonitorService {
    private EventHistory history = new EventHistory();
    private Map<Integer, PhilosopherState> states = new HashMap<>();

    public void receiveEvent(PhilosopherEvent event){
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

        states.put(event.getPhilosopherId(), state);

        history.addEvent(event);

    }

    public List<StateHistoryEntry> getHistory(){
        return history.getHistory();
    }

    public Map<Integer,PhilosopherState> getPhilosopherStates(){
        return states;
    }

}
