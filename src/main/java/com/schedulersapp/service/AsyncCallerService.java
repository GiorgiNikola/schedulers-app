package com.schedulersapp.service;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AsyncCallerService {

    private final CalculationService calculationService;

    public AsyncCallerService(CalculationService calculationService) {
        this.calculationService = calculationService;
    }

    @Async
    public void callCalculation() {
        System.out.println("გამოძახების წინ დრო: " + LocalDateTime.now());
        calculationService.heavyCalculation(1);
        System.out.println("გამოძახების შემდეგ დრო: " + LocalDateTime.now());
    }
}
