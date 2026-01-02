package org.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Around("execution(* org.example..*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        long t1 = System.currentTimeMillis();
        System.out.println("Début méthode : " + joinPoint.getSignature().getName());
        Object result = joinPoint.proceed();
        long t2 = System.currentTimeMillis();
        System.out.println("Fin méthode : " + joinPoint.getSignature().getName() + " | Durée : " + (t2 - t1) + "ms");
        return result;
    }
}
