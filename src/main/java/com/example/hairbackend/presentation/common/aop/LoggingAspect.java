package com.example.hairbackend.presentation.common.aop;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.CodeSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;


@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("within(com.example.hairbackend.presentation..*)")
    public void controllerMethods() {}

    @Before("controllerMethods()")
    public void loggingRequest(JoinPoint joinPoint) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        log.info("[LOG-REQUEST] Class Method: {}.{}", joinPoint.getTarget().getClass().getSimpleName(), joinPoint.getSignature().getName());
        if (request.getContentType() != null && request.getContentType().toLowerCase().contains("multipart/form-data")) {
            log.info("[LOG-REQUEST] Request Body: {}", Arrays.toString(joinPoint.getArgs()));
        }
        else {
            log.info("[LOG-REQUEST] Request Body: {}", objectMapper.writeValueAsString(joinPoint.getArgs()));
        }
    }
}