package com.example.monitorservice.kafka;

import com.example.monitorservice.models.MonitorService;
import com.example.monitorservice.models.PhilosopherEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.json.JsonMapper;

@Component
public class PhilosopherEventConsumer {

    private final MonitorService monitorService;
    private final JsonMapper jsonMapper;

    public PhilosopherEventConsumer(
            MonitorService monitorService,
            JsonMapper jsonMapper) {

        this.monitorService = monitorService;
        this.jsonMapper = jsonMapper;
    }

    @KafkaListener(topics = "philosopher-events")
    public void receive(String message) {

        // 1. Convertir le JSON Kafka en objet Java
        PhilosopherEvent event = jsonMapper.readValue(
                message,
                PhilosopherEvent.class
        );

        // 2. Transmettre l'événement au moniteur
        monitorService.receiveEvent(event);

        // 3. Afficher une trace de réception
        System.out.println(
                "Kafka reçu : Philosophe "
                        + event.getPhilosopherId()
                        + " -> " + event.getEventType()
                        + " (horloge = " + event.getTimestamp() + ")"
        );
    }
}