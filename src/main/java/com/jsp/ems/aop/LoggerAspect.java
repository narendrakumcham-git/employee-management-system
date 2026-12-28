package com.jsp.ems.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Slf4j
@Aspect
@Component
public class LoggerAspect {
    @Before("execution(* com.jsp.ems.*..*(..))")
    public void beforeEnteringMethod(JoinPoint joinPoint) {
        log.info("Entering in to");
        log.info("before: " + joinPoint.getSignature());

    }

    @After("execution(* com.jsp.ems.*..*(..))")
    public void afterEnteringMethod(JoinPoint joinPoint) {
        log.info("leaving from");
        log.info("after: " + joinPoint.getSignature());

    }
}
