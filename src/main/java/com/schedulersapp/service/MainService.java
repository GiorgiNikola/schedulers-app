package com.schedulersapp.service;

import org.springframework.stereotype.Service;

@Service
public class MainService {
    @LogExecutionTime
    public void doSomething() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("მეთოდი დასრულებულია!");
    }
}
