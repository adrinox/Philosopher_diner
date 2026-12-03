package com.philosopherservice;

import com.philosopherservice.service.PhilosopherActions;
import com.philosopherservice.models.PhilosopherEvent;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/philosophers")
@ConditionalOnProperty(
        name = "philosopher.simulation.enabled",
        havingValue = "false",
        matchIfMissing = true
)
public class PhilosopherController {

    private final PhilosopherActions actions;

    public PhilosopherController(PhilosopherActions actions) {
        this.actions = actions;
    }

    @PostMapping("/hungry")
    public PhilosopherEvent hungry() {
        return actions.hungry();
    }

    @PostMapping("/eat")
    public PhilosopherEvent eat() {
        return actions.eat();
    }

    @PostMapping("/finish")
    public PhilosopherEvent finish() {
        return actions.finish();
    }
}