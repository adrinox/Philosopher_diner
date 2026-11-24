package com.example.monitorservice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MonitorService {
    private EventHistory history = new EventHistory();
    private Map<Integer,PhilosopherMonitorState> states = new HashMap<>();

    public void receiveEvent(PhilosopherEvent event){

    }

    public List<StateHistoryEntry> getHistory(){
        return null;
    }


}
