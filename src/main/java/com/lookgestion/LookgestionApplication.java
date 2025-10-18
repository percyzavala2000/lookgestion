package com.lookgestion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import com.lookgestion.seed.SeedService;

@SpringBootApplication
public class LookgestionApplication {
    public static void main(String[] args) {
        SpringApplication.run(LookgestionApplication.class, args);
    }

    @Bean
    CommandLineRunner runSeed(@Value("${seed.enabled:false}") boolean seedEnabled, SeedService seedService) {
        return args -> {
            if (seedEnabled) {
                System.out.println("Seeding database...");
                seedService.seedAll();
            }
        };
    }
}
