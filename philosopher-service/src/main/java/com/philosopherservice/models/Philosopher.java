package com.philosopherservice.models;

import java.awt.*;

public class Philosopher {
    private int id;
    private PhilosopherState state;
    private int logicalClock;

    public Philosopher(int id){
        this.id = id;
        this.state=PhilosopherState.THINKING;
        this.logicalClock=0;
    }

    public int getId() {
        return id;
    }

}
