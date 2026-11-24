package com.example.monitorservice;

import java.util.ArrayList;
import java.util.List;

public class EventHistory {
    private List<PhilosopherEvent> events = new ArrayList<>();

    public void addEvent(PhilosopherEvent event){
        events.add(event);
    }

    public List<StateHistoryEntry> getHistory(){
        return null;
    }

}
