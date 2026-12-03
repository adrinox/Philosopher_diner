package com.example.monitorservice.models;

import java.util.List;
import java.util.Map;

public class Dashboard {

    private MonitorService monitorService;

    public Dashboard(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    public void displayPhilosophers() {
        displayCurrentStates();
    }

    public void displayHistory() {

        List<StateHistoryEntry> history =
                monitorService.getHistory();

        for (StateHistoryEntry entry : history) {
            System.out.println(
                    "Philosophe " + entry.getPhilosopherId()
                            + " : " + entry.getState()
                            + " - Timestamp " + entry.getTimestamp()
            );
        }
    }

    public void displayCurrentStates() {

        Map<Integer, PhilosopherState> states =
                monitorService.getPhilosopherStates();

        for (Map.Entry<Integer, PhilosopherState> entry
                : states.entrySet()) {

            System.out.println(
                    "Philosophe " + entry.getKey()
                            + " : " + entry.getValue()
            );
        }
    }
}
