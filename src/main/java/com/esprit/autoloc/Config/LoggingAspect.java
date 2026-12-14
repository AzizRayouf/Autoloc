package com.esprit.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class LoggingAspect {

    @Pointcut("execution(* com.esprit.autoloc.service.impls.*Service.*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint) {
        log.info(">> Appel de {}.{}() avec arguments = {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "coucheService()", returning = "result")
    public void logSortie(JoinPoint joinPoint, Object result) {
        log.info("<< Sortie de {}.{}() avec résultat = {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                result);
    }
}