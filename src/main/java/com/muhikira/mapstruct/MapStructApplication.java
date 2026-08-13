/*
 * Brief: Spring Boot application entry point. Starts the MapStruct demo app.
 * Purpose: Small, straightforward main class to bootstrap the Spring context.
 */
package com.muhikira.mapstruct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MapStructApplication {

    // Brief: Application entry point that boots the Spring context and starts the app.
    public static void main(String[] args) {
        SpringApplication.run(MapStructApplication.class, args);
    }

}
