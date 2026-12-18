package tn.esprit.autolocapi.config;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* tn.esprit.autolocapi.service..*(..))")
    public void serviceMethods() {
    }

    @Before("serviceMethods()")
    public void logMethodEntry(JoinPoint joinPoint) {
        LOGGER.info("Entering service method {} with arguments {}",
                joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
    }

    @After("serviceMethods()")
    public void logMethodExit(JoinPoint joinPoint) {
        LOGGER.info("Finished service method {}", joinPoint.getSignature().getName());
    }
}
