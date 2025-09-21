package com.schedulersapp.service;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogExecutionTimeAspect {

    private static final Logger logger = LoggerFactory.getLogger(LogExecutionTimeAspect.class.getName());

    @Pointcut("@annotation(com.schedulersapp.service.LogExecutionTime)")
    private void annotatedBy(){}

    @Around(value = "annotatedBy()")
    public Object logExecutionTime(final ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        System.out.println("Executing " + joinPoint.getSignature().getName());

        Object proceed = joinPoint.proceed();

        Long executionTime = System.currentTimeMillis() - startTime;

        logger.info("{} შესრულდა {}ms-ში", joinPoint.getSignature(), executionTime);

        return proceed;
    }
}
