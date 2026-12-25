package com.example.demo.SpringFundamentals;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    NotificationService notificationService() {
        System.out.println("Custom way to manage objects... still managed by Spring");
        return new NotificationService();
    }
}
