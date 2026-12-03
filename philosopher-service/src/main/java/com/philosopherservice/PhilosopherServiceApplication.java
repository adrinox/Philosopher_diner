package com.philosopherservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PhilosopherServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhilosopherServiceApplication.class, args);
    }

}
