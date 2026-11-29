package com.philosopherservice.kafka;
import com.philosopherservice.models.PhilosopherEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PhilosopherEventProducer {
    private final KafkaTemplate<String, PhilosopherEvent> kafkaTemplate;

    public PhilosopherEventProducer(
            KafkaTemplate<String, PhilosopherEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(PhilosopherEvent event) {

        kafkaTemplate.send(
                "philosopher-events",
                String.valueOf(event.getPhilosopherID()),
                event
        ).whenComplete((result, exception) -> {
            if (exception != null) {
                System.err.println("Erreur Kafka : " + exception.getMessage());
            } else {
                System.out.println("Événement envoyé : " + event.getEventType());
            }
        });
    }
}
