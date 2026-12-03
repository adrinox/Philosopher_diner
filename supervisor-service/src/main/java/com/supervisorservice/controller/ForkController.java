package com.supervisorservice.controller;

import com.supervisorservice.service.ForkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/forks")
public class ForkController {

    private final ForkService forkService;

    public ForkController(ForkService forkService) {
        this.forkService = forkService;
    }

    @GetMapping
    public Map<Integer, Integer> getForks() {
        return forkService.getForkOwners();
    }

    @GetMapping("/{id}/available")
    public boolean isAvailable(@PathVariable int id) {
        return forkService.isAvailable(id);
    }

    @PostMapping("/{id}/acquire")
    public ResponseEntity<Void> acquire(
            @PathVariable int id,
            @RequestParam int philosopherId) {

        boolean acquired =
                forkService.acquire(id, philosopherId);

        if (acquired) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .build();
    }

    @PostMapping("/{id}/release")
    public ResponseEntity<Void> release(
            @PathVariable int id,
            @RequestParam int philosopherId) {

        boolean released =
                forkService.release(id, philosopherId);

        if (released) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .build();
    }
}
