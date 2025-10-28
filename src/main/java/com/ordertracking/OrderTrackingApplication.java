package com.ordertracking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderTrackingApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderTrackingApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("📦 Order Tracking System Started!");
        System.out.println("========================================");
        System.out.println("🌐 Web Application: http://localhost:8080");
        System.out.println("📡 REST API: http://localhost:8080/api");
        System.out.println("========================================\n");
    }
}

