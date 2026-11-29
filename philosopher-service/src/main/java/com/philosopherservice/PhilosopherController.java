package com.philosopherservice;

import com.philosopherservice.models.Philosopher;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/philosophers")
public class PhilosopherController {

    private final Philosopher philosopher;

    public PhilosopherController(Philosopher philosopher) {
        this.philosopher = philosopher;
    }

    @PostMapping("/hungry")
    public void hungry() {
        philosopher.getHungry();
    }

    @PostMapping("/eat")
    public void eat() {
        philosopher.eat();
    }

    @PostMapping("/finish")
    public void finish() {
        philosopher.finishEating();
    }
}
