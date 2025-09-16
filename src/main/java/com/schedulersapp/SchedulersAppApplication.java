package com.schedulersapp;

import com.schedulersapp.service.AsyncCallerService;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.GetMapping;

@AllArgsConstructor
@SpringBootApplication
@EnableScheduling
@EnableAsync
public class SchedulersAppApplication implements CommandLineRunner {

    private final AsyncCallerService asyncCallerService;

    public static void main(String[] args) {
        SpringApplication.run(SchedulersAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 აპლიკაცია გაეშვა!");
        asyncCallerService.callCalculation();
    }
}
