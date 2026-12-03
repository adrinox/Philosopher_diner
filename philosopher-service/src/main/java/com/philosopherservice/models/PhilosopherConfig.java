package com.philosopherservice.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhilosopherConfig {

    @Bean
    public Philosopher philosopher(
            @Value("${philosopher.id:1}") int id) {

        return new Philosopher(id);
    }
}