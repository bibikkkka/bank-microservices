package ru.t1.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
public class AccountProcessingApplication {
    public static void main(String[] args) {
        SpringApplication.run(AccountProcessingApplication.class, args);
//        System.out.printf("Account, Hello and welcome!");
    }
}