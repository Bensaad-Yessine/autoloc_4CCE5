package tn.esprit.autolocapi.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final long SLOW_METHOD_THRESHOLD_MS = 1000;

    @Around("execution(* tn.esprit.autolocapi.service..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long durationMs = (System.nanoTime() - startTime) / 1_000_000;
            String methodName = joinPoint.getSignature().getName();
            if (durationMs > SLOW_METHOD_THRESHOLD_MS) {
                LOGGER.warn("Service method {} took {} ms (threshold: {} ms)",
                        methodName, durationMs, SLOW_METHOD_THRESHOLD_MS);
            } else {
                LOGGER.info("Service method {} took {} ms", methodName, durationMs);
            }
        }
    }
}
