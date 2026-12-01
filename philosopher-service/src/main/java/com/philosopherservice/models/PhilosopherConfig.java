package com.philosopherservice.models;

import com.philosopherservice.models.Philosopher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhilosopherConfig {

    @Bean
    public Philosopher philosopher() {
        return new Philosopher(1);
    }
}