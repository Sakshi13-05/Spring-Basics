package com.example.demo.SpringFundamentals;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeanCreation implements CommandLineRunner {
    @Autowired
    NotificationService service;

    public static void main(String[] args) {
        SpringApplication.run(BeanCreation.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        service.send();
    }
}
