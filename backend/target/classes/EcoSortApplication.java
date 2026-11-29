package com.ecosort;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcoSortApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoSortApplication.class, args);
        System.out.println("🌱 EcoSort Backend Application Successfully Started!");
    }
}