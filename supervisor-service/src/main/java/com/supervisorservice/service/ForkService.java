package com.supervisorservice.service;
import com.supervisorservice.model.Fork;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

@Service
public class ForkService {

    private final Map<Integer, Fork> forks = new HashMap<>();

    public ForkService(
            @Value("${supervisor.fork-count:3}") int count) {

        if (count < 2) {
            throw new IllegalArgumentException(
                    "Il faut au moins deux fourchettes");
        }

        for (int i = 1; i <= count; i++) {
            forks.put(i, new Fork(i));
        }
    }

    private Fork findFork(int forkId) {
        Fork fork = forks.get(forkId);

        if (fork == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Fourchette inconnue : " + forkId);
        }

        return fork;
    }

    public boolean isAvailable(int forkId) {
        return findFork(forkId).isAvailable();
    }

    public boolean acquire(int forkId, int philosopherId) {
        Fork fork = findFork(forkId);

        if (!fork.isAvailable()) {
            return false;
        }

        fork.assignTo(philosopherId);
        return true;
    }

    public boolean release(int forkId, int philosopherId) {
        Fork fork = findFork(forkId);

        if (!Integer.valueOf(philosopherId)
                .equals(fork.getOwnerId())) {
            return false;
        }

        fork.release();
        return true;
    }

    public Map<Integer, Integer> getForkOwners() {
        Map<Integer, Integer> result = new TreeMap<>();

        for (Fork fork : forks.values()) {
            result.put(fork.getId(), fork.getOwnerId());
        }

        return result;
    }
}
