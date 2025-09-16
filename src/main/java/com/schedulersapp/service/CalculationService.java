package com.schedulersapp.service;

import org.springframework.stereotype.Service;

@Service
public class CalculationService {

    public int heavyCalculation(int number) {
        for (int i = 0; i < 1_000_000; i++) {
            number++;
        }
        System.out.println("მიღებული შედეგი: " + number);
        return number;
    }
}