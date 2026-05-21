package org.example.ss07javaservicebai03.aspect;

import org.example.ss07javaservicebai03.exception.OtpRequiredException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpValidationAspect {

    @Around("@annotation(org.example.ss07javaservicebai03.annotation.RequiresOTP)")
    public Object validateOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = extractOtp(args);

        if (otp == null || otp.isBlank()) {
            throw new OtpRequiredException("OTP không được để trống");
        }

        return joinPoint.proceed();
    }

    private String extractOtp(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String) {
                return (String) args[i];
            }
        }

        return null;
    }
}

