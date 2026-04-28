package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ProjectManagmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectManagmentApplication.class, args);
    }

    /**
     * RestTemplate Bean - Needed to call Notification Microservice
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}