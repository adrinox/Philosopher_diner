package com.philosopherservice.service;

import com.philosopherservice.kafka.PhilosopherEventProducer;
import com.philosopherservice.models.Philosopher;
import com.philosopherservice.models.PhilosopherEvent;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class PhilosopherActions {

    private final Philosopher philosopher;
    private final PhilosopherEventProducer producer;

    public PhilosopherActions(
            Philosopher philosopher,
            PhilosopherEventProducer producer) {
        this.philosopher = philosopher;
        this.producer = producer;
    }

    public synchronized PhilosopherEvent hungry() {
        return publish(philosopher.getHungry());
    }

    public synchronized PhilosopherEvent eat() {
        return publish(philosopher.eat());
    }

    public synchronized PhilosopherEvent finish() {
        return publish(philosopher.finishEating());
    }

    private PhilosopherEvent publish(PhilosopherEvent event) {
        try {
            producer.publish(event).get(10, TimeUnit.SECONDS);
            return event;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Publication Kafka interrompue", e);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Échec de publication Kafka", e);
        }
    }
}