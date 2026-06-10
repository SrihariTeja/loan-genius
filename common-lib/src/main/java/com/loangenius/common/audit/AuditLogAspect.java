package com.loangenius.common.audit;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class AuditLogAspect {
    @Before("within(@org.springframework.web.bind.annotation.RestController *)")
    public void beforeController(JoinPoint joinPoint) {
        HttpServletRequest request = currentRequest();
        String correlationId = request != null ? (String) request.getAttribute("X-Correlation-Id") : "unknown";
        log.info("AuditRequest correlationId={} controller={} args={}", correlationId, joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "within(@org.springframework.web.bind.annotation.RestController *)", returning = "result")
    public void afterController(JoinPoint joinPoint, Object result) {
        HttpServletRequest request = currentRequest();
        String correlationId = request != null ? (String) request.getAttribute("X-Correlation-Id") : "unknown";
        log.info("AuditResponse correlationId={} controller={} result={}", correlationId, joinPoint.getSignature(), result);
    }

    private HttpServletRequest currentRequest() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if (attributes instanceof org.springframework.web.context.request.ServletRequestAttributes servletRequestAttributes) {
            return servletRequestAttributes.getRequest();
        }
        return null;
    }
}
