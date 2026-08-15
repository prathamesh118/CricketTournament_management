package com.cricket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CricketApplication {
    public static void main(String[] args) {
        SpringApplication.run(CricketApplication.class, args);
        System.out.println("\n✅  Cricket Tournament System started → http://localhost:8080\n");
    }
}
