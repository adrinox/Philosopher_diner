package com.supervisorservice.model;

public class Fork {

    private final int id;
    private Integer ownerId;

    public Fork(int id) {
        this.id = id;
        this.ownerId = null;
    }

    public int getId() {
        return id;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public boolean isAvailable() {
        return ownerId == null;
    }

    public void assignTo(int philosopherId) {
        this.ownerId = philosopherId;
    }

    public void release() {
        this.ownerId = null;
    }
}