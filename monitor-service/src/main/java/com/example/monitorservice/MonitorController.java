package com.example.monitorservice;

import com.example.monitorservice.models.MonitorService;
import com.example.monitorservice.models.PhilosopherState;
import com.example.monitorservice.models.StateHistoryEntry;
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