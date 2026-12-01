package com.philosopherservice;

import com.philosopherservice.models.Philosopher;
import com.philosopherservice.models.PhilosopherEvent;
import com.philosopherservice.kafka.PhilosopherEventProducer;

import org.springframework.web.bind.annotation.*;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/philosophers")
public class PhilosopherController {

    private final Philosopher philosopher;
    private final PhilosopherEventProducer producer;

    public PhilosopherController(
            Philosopher philosopher,
            PhilosopherEventProducer producer) {

        this.philosopher = philosopher;
        this.producer = producer;
    }

    @PostMapping("/hungry")
    public synchronized PhilosopherEvent hungry() throws Exception {
        PhilosopherEvent event = philosopher.getHungry();
        producer.publish(event).get(10, TimeUnit.SECONDS);
        return event;
    }

    @PostMapping("/eat")
    public synchronized PhilosopherEvent eat() throws Exception {
        PhilosopherEvent event = philosopher.eat();
        producer.publish(event).get(10, TimeUnit.SECONDS);
        return event;
    }

    @PostMapping("/finish")
    public synchronized PhilosopherEvent finish() throws Exception {
        PhilosopherEvent event = philosopher.finishEating();
        producer.publish(event).get(10, TimeUnit.SECONDS);
        return event;
    }
}