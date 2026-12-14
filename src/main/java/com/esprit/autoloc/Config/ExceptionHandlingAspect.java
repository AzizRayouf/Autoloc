package com.esprit.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * TP 03 : gestion centralisée des exceptions de la couche service.
 */
@Slf4j
@Component
@Aspect
public class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.esprit.autoloc.service.impls.*.*(..))",
            throwing = "exception"
    )
    public void logException(JoinPoint joinPoint, Throwable exception) {
        log.error("!!! Exception dans {}.{}() : {} - {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}