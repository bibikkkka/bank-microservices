package ru.t1.project;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
public class ClientProcessingApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientProcessingApplication.class, args);
//        System.out.printf("Hello and welcome!");
    }
}