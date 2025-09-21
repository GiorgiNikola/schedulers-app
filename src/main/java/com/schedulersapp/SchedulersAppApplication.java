package com.schedulersapp;

import com.schedulersapp.service.MainService;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@AllArgsConstructor
@SpringBootApplication
@EnableScheduling
@EnableAsync
public class SchedulersAppApplication implements CommandLineRunner {

    private final MainService mainService;

    public static void main(String[] args) {
        SpringApplication.run(SchedulersAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        mainService.doSomething();
    }
}
