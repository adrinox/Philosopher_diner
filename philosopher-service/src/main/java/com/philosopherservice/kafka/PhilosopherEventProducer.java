
package com.philosopherservice.kafka;

import com.philosopherservice.models.PhilosopherEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class PhilosopherEventProducer {

    private static final String TOPIC = "philosopher-events";

    private final KafkaTemplate<String, PhilosopherEvent> kafkaTemplate;

    public PhilosopherEventProducer(
            KafkaTemplate<String, PhilosopherEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public CompletableFuture<SendResult<String, PhilosopherEvent>>
    publish(PhilosopherEvent event) {

        String key = String.valueOf(event.getPhilosopherId());

        try {
            return kafkaTemplate.send(TOPIC, key, event)
                    .whenComplete((result, exception) -> {

                        if (exception != null) {
                            System.err.println(
                                    "Erreur Kafka pour P"
                                            + event.getPhilosopherId()
                                            + " : " + exception.getMessage()
                            );
                        } else {
                            System.out.println(
                                    "Kafka : philosophe "
                                            + event.getPhilosopherId()
                                            + " -> " + event.getEventType()
                                            + " (horloge = "
                                            + event.getTimestamp() + ")"
                            );
                        }
                    });

        } catch (Exception exception) {

            System.err.println(
                    "Erreur immédiate Kafka : "
                            + exception.getMessage()
            );

            return CompletableFuture.failedFuture(exception);
        }
    }
}
