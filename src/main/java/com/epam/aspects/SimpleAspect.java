package com.epam.aspects;

import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.aspectj.lang.annotation.Aspect;

@Aspect
@Component
public class SimpleAspect {
    @Pointcut("execution(* transfer(..))")
    private void anyOldTransfer() {

    }
}
