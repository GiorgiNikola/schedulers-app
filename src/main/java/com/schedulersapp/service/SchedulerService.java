package com.schedulersapp.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class SchedulerService {

    // fixedRate - ყოველ 2 წამში ერთხელ
    @Scheduled(fixedRate = 2000)
    public void runEveryTwoSeconds() {
        System.out.println("გავიდა 2 წამი");
    }

    // fixedDelay - ყოველ 3 წამში ერთხელ, წინა ტასკის დასრულებიდან
    @Scheduled(fixedDelay = 3000)
    public void runWithFixedDelay() {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("ამჟამინდელი დრო: " + time);
    }

    // cron - ყოველი დღის 06:15-ზე
    @Scheduled(cron = "0 15 6 * * *")
    public void runAtSixFifteen() {
        System.out.println("cron job გაეშვა 06:15-ზე!");
    }
}