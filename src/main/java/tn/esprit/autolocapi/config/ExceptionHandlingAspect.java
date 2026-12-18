package tn.esprit.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autolocapi.service..*(..))",
            throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        LOGGER.error("Service method {} threw {}: {}",
                joinPoint.getSignature().getName(), ex.getClass().getName(), ex.getMessage());
    }
}
