package com.seha.mvcaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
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


    @Before("forAppFlow()")
    public void before(JoinPoint joinPoint) {

        //display method we are calling
        String method1 = joinPoint.getSignature().toShortString();
        logger1.info("::::::::::LOGGER:::::::::: in @Before: calling method:\t" + method1);

        //display the arguments
        Object[] args = joinPoint.getArgs();

        for (var arg : args){
            logger1.info("  ::::::::::LOGGER:::::::::: argument: " + arg);
        }
    }

    @AfterReturning(
            pointcut = "forAppFlow()",
            returning = "result"
    )
    public void afterReturning(JoinPoint joinPoint, Object result){

        //display method we are calling
        String method1 = joinPoint.getSignature().toShortString();
        logger1.info("::::::::::LOGGER:::::::::: in @AfterReturning: calling method:\t" + method1);

        //display data returned
        logger1.info("=======>> result: " + result);

    }


}
