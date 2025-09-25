package ru.t1.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
public class CreditProcessingApplication {
    public static void main(String[] args) {
        SpringApplication.run(CreditProcessingApplication.class, args);
    }
}