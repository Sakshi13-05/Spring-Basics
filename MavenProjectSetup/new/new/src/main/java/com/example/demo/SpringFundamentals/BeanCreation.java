package com.example.demo.SpringFundamentals;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@SpringBootApplication
public class BeanCreation implements CommandLineRunner {
    @Autowired
    NotificationService service1;

    @Autowired
    NotificationService service2;

    public static void main(String[] args) {
        SpringApplication.run(BeanCreation.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // 1
        // service.send();
        System.out.println(service1.hashCode());
        System.out.println(service2.hashCode());

    }

    @PostConstruct
    public void init() {
        // 2
        System.out.println("Initialization logic");
    }

    @PreDestroy
    public void destroy() {
        // 3
        System.out.println("Destroy Logic");
    }
}

// op
// 4,2,1,3
