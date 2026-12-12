package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autolocapi.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = joinPoint.getSignature().getName();
            log.info("[PERFORMANCE] {} exécutée en {} ms", methode, duree);
            if (duree > SEUIL_MS) {
                log.warn("[PERFORMANCE] ATTENTION : la méthode {} est lente ({} ms > {} ms)",
                        methode, duree, SEUIL_MS);
            }
        }
    }
}