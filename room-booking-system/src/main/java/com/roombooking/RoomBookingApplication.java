package com.roombooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ============================================
 * ROOM BOOKING MANAGEMENT SYSTEM
 * ============================================
 *
 * @SpringBootApplication is a shortcut annotation that combines:
 *   - @Configuration      : marks as config class
 *   - @EnableAutoConfiguration : auto-configures Spring Boot
 *   - @ComponentScan      : scans for Spring components
 *
 * This is the entry point of our Spring Boot application.
 */
@SpringBootApplication
public class RoomBookingApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoomBookingApplication.class, args);
        System.out.println("===========================================");
        System.out.println("  Room Booking System Started Successfully!");
        System.out.println("  API Base URL: http://localhost:8080/api");
        System.out.println("===========================================");
    }
}
