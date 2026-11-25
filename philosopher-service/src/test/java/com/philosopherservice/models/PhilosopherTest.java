package com.philosopherservice.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PhilosopherTest {

    @Test
    void testInitialisation() {
        Philosopher p = new Philosopher(1);

        assertEquals(1, p.getId());
        assertEquals(PhilosopherState.THINKING, p.getState());
        assertEquals(0, p.getClock().getCounter());
    }

    @Test
    void testHorlogeLogique() {
        LogicalClock clock = new LogicalClock(0);

        clock.tick();
        assertEquals(1, clock.getCounter());

        clock.tick();
        assertEquals(2, clock.getCounter());
    }

    @Test
    void testCyclePhilosophe() {
        Philosopher p = new Philosopher(1);

        // Le philosophe a faim
        p.setState(PhilosopherState.HUNGRY);
        p.getClock().tick();

        PhilosopherEvent hungry = new PhilosopherEvent(
                p.getId(),
                PhilosopherEventType.HUNGRY,
                p.getClock().getCounter()
        );

        assertEquals(PhilosopherEventType.HUNGRY, hungry.getEventType());
        assertEquals(1, hungry.getLogicalTime());

        // Il commence à manger
        p.setState(PhilosopherState.EATING);
        p.getClock().tick();

        PhilosopherEvent eating = new PhilosopherEvent(
                p.getId(),
                PhilosopherEventType.EATING,
                p.getClock().getCounter()
        );

        assertEquals(PhilosopherEventType.EATING, eating.getEventType());
        assertEquals(2, eating.getLogicalTime());

        // Il termine son repas
        p.getClock().tick();

        PhilosopherEvent done = new PhilosopherEvent(
                p.getId(),
                PhilosopherEventType.DONE,
                p.getClock().getCounter()
        );

        p.setState(PhilosopherState.THINKING);

        assertEquals(PhilosopherEventType.DONE, done.getEventType());
        assertEquals(3, done.getLogicalTime());
        assertEquals(PhilosopherState.THINKING, p.getState());

        // Les anciens événements conservent leur valeur
        assertEquals(1, hungry.getLogicalTime());
        assertEquals(2, eating.getLogicalTime());
    }
}