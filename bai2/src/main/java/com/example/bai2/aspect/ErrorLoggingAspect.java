package com.example.bai2.aspect;

import com.example.bai2.model.entity.ErrorLog;
import com.example.bai2.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ErrorLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut =
                    "execution(* com.example.bai2.service..*(..))",
            throwing = "ex"
    )
    public void logError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        ErrorLog errorLog = new ErrorLog();

        errorLog.setTimestamp(LocalDateTime.now());

        errorLog.setMethodName(
                joinPoint.getSignature().getName()
        );

        errorLog.setExceptionMessage(
                ex.getMessage()
        );

        errorLogRepository.save(errorLog);
    }
}