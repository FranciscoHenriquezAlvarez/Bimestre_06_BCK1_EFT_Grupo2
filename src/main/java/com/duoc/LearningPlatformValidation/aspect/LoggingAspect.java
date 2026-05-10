package com.duoc.LearningPlatformValidation.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Aspecto para registrar ejecucion de la capa service
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.duoc.LearningPlatformValidation.service.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("Iniciando {}", joinPoint.getSignature().toShortString());
    }

    @AfterReturning("execution(* com.duoc.LearningPlatformValidation.service.*.*(..))")
    public void logMethodSuccess(JoinPoint joinPoint) {
        logger.info("Finalizo correctamente {}", joinPoint.getSignature().toShortString());
    }

    @AfterThrowing(
            pointcut = "execution(* com.duoc.LearningPlatformValidation.service.*.*(..))",
            throwing = "exception"
    )
    public void logMethodError(JoinPoint joinPoint, Throwable exception) {
        logger.error(
                "Error en {}: {}",
                joinPoint.getSignature().toShortString(),
                exception.getMessage(),
                exception
        );
    }
}
