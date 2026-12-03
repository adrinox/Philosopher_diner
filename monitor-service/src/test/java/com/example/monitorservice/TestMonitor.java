package com.example.monitorservice;

import com.example.monitorservice.models.Dashboard;
import com.example.monitorservice.models.MonitorService;
import com.example.monitorservice.models.PhilosopherEvent;

public class TestMonitor {

    public static void main(String[] args) {

        // Création du moniteur
        MonitorService monitor = new MonitorService();

        // Création d'un événement HUNGRY
        PhilosopherEvent event1 =
                new PhilosopherEvent();

        monitor.receiveEvent(event1);

        // Création d'un événement EATING
        PhilosopherEvent event2 =
                new PhilosopherEvent();

        monitor.receiveEvent(event2);

        // Création d'un événement DONE
        PhilosopherEvent event3 =
                new PhilosopherEvent();

        monitor.receiveEvent(event3);

        // Affichage du Dashboard
        Dashboard dashboard = new Dashboard(monitor);

        System.out.println("=== ÉTATS ACTUELS ===");
        dashboard.displayCurrentStates();

        System.out.println("=== HISTORIQUE ===");
        dashboard.displayHistory();
    }
}