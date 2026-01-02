package org.example.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.service.SecurityService;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    @Before("execution(* org.example.service.Dessin.*(..)) && !execution(* org.example.service.Dessin.afficher(..))")
    public void checkSecurity() {
        if (!SecurityService.hasRole("ADMIN")) {
            throw new SecurityException("Accès refusé : Rôle ADMIN requis");
        }
    }
}
