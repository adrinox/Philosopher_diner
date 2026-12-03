package com.philosopherservice.service;

import com.philosopherservice.client.ForkClient;
import com.philosopherservice.models.Philosopher;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
@ConditionalOnProperty(
        name = "philosopher.simulation.enabled",
        havingValue = "true"
)
public class PhilosopherSimulation {

    private final PhilosopherActions actions;
    private final Philosopher philosopher;
    private final ForkClient forkClient;
    private final int philosopherCount;

    public PhilosopherSimulation(
            PhilosopherActions actions,
            Philosopher philosopher,
            ForkClient forkClient,
            @Value("${philosopher.count:3}") int philosopherCount) {

        this.actions = actions;
        this.philosopher = philosopher;
        this.forkClient = forkClient;
        this.philosopherCount = philosopherCount;

        if (philosopherCount < 2
                || philosopher.getId() < 1
                || philosopher.getId() > philosopherCount) {

            throw new IllegalArgumentException(
                    "Configuration des philosophes invalide");
        }
    }

    @Scheduled(initialDelay = 1000, fixedDelay = 1000)
    public void runCycle() {

        int id = philosopher.getId();

        // Convention circulaire des fourchettes
        int firstFork = id;
        int secondFork = (id % philosopherCount) + 1;

        try {
            System.out.println("P" + id + " : THINKING");
            pauseRandom(2000, 5000);

            actions.hungry();
            System.out.println("P" + id + " : HUNGRY");

            // Première fourchette
            waitForFork(firstFork);

            try {
                // Délai pour rendre les conflits observables
                Thread.sleep(200);

                // Deuxième fourchette
                waitForFork(secondFork);

                try {
                    // Les deux fourchettes sont obtenues
                    actions.eat();

                    System.out.println("P" + id + " : EATING");
                    pauseRandom(1000, 3000);

                } finally {
                    forkClient.release(secondFork, id);
                    System.out.println(
                            "P" + id + " libère F" + secondFork);
                }

            } finally {
                forkClient.release(firstFork, id);
                System.out.println(
                        "P" + id + " libère F" + firstFork);
            }

            actions.finish();
            System.out.println("P" + id + " : DONE");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } catch (RuntimeException e) {
            System.err.println(
                    "Erreur philosophe " + id + " : "
                            + e.getMessage());
        }
    }

    private void waitForFork(int forkId)
            throws InterruptedException {

        int id = philosopher.getId();

        while (!Thread.currentThread().isInterrupted()) {

            boolean available =
                    forkClient.isAvailable(forkId);

            if (available && forkClient.acquire(forkId, id)) {
                System.out.println(
                        "P" + id + " obtient F" + forkId);
                return;
            }

            System.out.println(
                    "P" + id + " attend F" + forkId);

            Thread.sleep(250);
        }

        throw new InterruptedException(
                "Attente de fourchette interrompue");
    }

    private void pauseRandom(int min, int max)
            throws InterruptedException {

        long duration =
                ThreadLocalRandom.current()
                        .nextLong(min, max + 1);

        Thread.sleep(duration);
    }
}