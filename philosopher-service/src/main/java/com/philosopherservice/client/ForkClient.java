package com.philosopherservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
public class ForkClient {

    private final RestClient restClient;

    public ForkClient(
            RestClient.Builder builder,
            @Value("${supervisor.url:http://localhost:8090}")
            String supervisorUrl) {

        this.restClient = builder
                .baseUrl(supervisorUrl)
                .build();
    }

    public boolean isAvailable(int forkId) {
        Boolean result = restClient.get()
                .uri("/forks/{id}/available", forkId)
                .retrieve()
                .body(Boolean.class);

        return Boolean.TRUE.equals(result);
    }

    public boolean acquire(int forkId, int philosopherId) {
        try {
            restClient.post()
                    .uri(
                            "/forks/{id}/acquire?philosopherId={pid}",
                            forkId, philosopherId
                    )
                    .retrieve()
                    .toBodilessEntity();

            return true;

        } catch (HttpClientErrorException.Conflict e) {
            return false;
        }
    }

    public void release(int forkId, int philosopherId) {
        restClient.post()
                .uri(
                        "/forks/{id}/release?philosopherId={pid}",
                        forkId, philosopherId
                )
                .retrieve()
                .toBodilessEntity();
    }
}