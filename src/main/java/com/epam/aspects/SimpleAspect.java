package com.epam.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.aspectj.lang.annotation.Aspect;

@Aspect
@Component
public class SimpleAspect {

    @Before("within(com.epam..*)")
    private void beforeAnyMethod() {
        System.out.println(">>> BEFORE the methods runs");
    }

    @After("within(com.epam..*)")
    private void afterAnyMethod() {
        System.out.println(">>> AFTER the methods runs");
    }

}
