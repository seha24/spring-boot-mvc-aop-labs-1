package com.seha.mvcaop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class LoggingAspect {

    //setup logger
    private Logger logger1 = Logger.getLogger(getClass().getName());

    //setup Pointcut declarations
    @Pointcut("execution(* com.seha.mvcaop.controller.*.*(..))")
    private void forControllerPackage(){}

    @Pointcut("execution(* com.seha.mvcaop.dao.*.*(..))")
    private void forDAOPackage(){}

    @Pointcut("execution(* com.seha.mvcaop.service.*.*(..))")
    private void forServicePackage(){}

    //combine
    @Pointcut("forControllerPackage() || forDAOPackage() || forServicePackage()")
    public void forAppFlow(){}



}
