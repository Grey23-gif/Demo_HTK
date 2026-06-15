package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.demo.service.BookService.createBook(..)) || " +
            "execution(* com.example.demo.service.BookService.updateBook(..)) || " +
            "execution(* com.example.demo.service.BookService.patchBook(..))")
    public void logMethodName(JoinPoint joinPoint) {
        System.out.println("Method Name: " + joinPoint.getSignature().getName());
    }
}