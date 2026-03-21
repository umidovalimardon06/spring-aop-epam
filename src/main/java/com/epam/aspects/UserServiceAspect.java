package com.epam.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UserServiceAspect {
    @AfterThrowing(
            pointcut = "execution(* com.epam.service.UserService.*(..))",
            throwing = "ex"
    )
    public void afterThrowing(Exception ex) {
        System.out.println("!!! EXCEPTION: " + ex.getMessage());
    }

    @After("execution(* com.epam.service.UserService.*(..))")
    public void afterFinally() {
        System.out.println("<<< AFTER (finally)");
    }

    @Around("execution(* com.epam.service.UserService.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("BEFORE");
        Object result = pjp.proceed();
        System.out.println("AFTER");
        return result;
    }
}
