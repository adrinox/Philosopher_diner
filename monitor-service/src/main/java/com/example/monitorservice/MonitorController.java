package com.example.monitorservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/events")
public class MonitorController {

    private MonitorService monitorService;

    public MonitorController(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    // Recevoir les événements du philosopher-service
    @PostMapping
    public void receiveEvent(@RequestBody PhilosopherEvent event) {
        monitorService.receiveEvent(event);
    }

    // Consulter les états actuels
    @GetMapping("/states")
    public Map<Integer, PhilosopherState> getStates() {
        return monitorService.getPhilosopherStates();
    }

    // Consulter l'historique
    @GetMapping("/history")
    public List<StateHistoryEntry> getHistory() {
        return monitorService.getHistory();
    }
}