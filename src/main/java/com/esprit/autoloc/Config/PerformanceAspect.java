package com.esprit.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * TP 02 : mesure du temps d'exécution des méthodes de la couche service.
 */
@Slf4j
@Component
@Aspect
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* com.esprit.autoloc.service.impls.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.nanoTime();
        try {
            // Exécute la vraie méthode et retourne son résultat
            return joinPoint.proceed();
        } finally {
            // S'exécute aussi si la méthode lève une exception
            long dureeMs = (System.nanoTime() - debut) / 1_000_000;
            String methode = joinPoint.getSignature().toShortString();
            log.info("Temps d'exécution de {} : {} ms", methode, dureeMs);
            if (dureeMs > SEUIL_MS) {
                log.warn("METHODE LENTE : {} a pris {} ms (seuil = {} ms)", methode, dureeMs, SEUIL_MS);
            }
        }
    }
}