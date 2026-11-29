package com.philosopherservice.controller;
import com.philosopherservice.kafka.PhilosopherEventProducer;
import com.philosopherservice.models.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

@RestController
@Profile("dev")
@RequestMapping("/dev")
public class EventController {private final Philosopher philosopher;
    private final PhilosopherEventProducer producer;

    public EventController(
            PhilosopherEventProducer producer,
            @Value("${philosopher.id:1}") int id) {

        this.producer = producer;
        this.philosopher = new Philosopher(id);
    }

    @PostMapping("/events/{type}")
    public synchronized PhilosopherEvent sendEvent(
            @PathVariable PhilosopherEventType type) {

        switch (type) {
            case HUNGRY ->
                    philosopher.setState(PhilosopherState.HUNGRY);

            case EATING ->
                    philosopher.setState(PhilosopherState.EATING);

            case DONE ->
                    philosopher.setState(PhilosopherState.THINKING);
        }

        // Avancer l'horloge logique
        philosopher.getClock().tick();

        // Construire l'événement
        PhilosopherEvent event = new PhilosopherEvent(
                philosopher.getId(),
                type,
                philosopher.getClock().getCounter()
        );

        // Publication vers Kafka
        producer.publish(event);

        return event;
    }
}
