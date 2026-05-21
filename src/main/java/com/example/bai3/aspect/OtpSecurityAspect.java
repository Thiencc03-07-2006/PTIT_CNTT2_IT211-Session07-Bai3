package com.example.bai3.aspect;

import com.example.bai3.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(requiresOTP)")
    public Object validateOtp(
            ProceedingJoinPoint joinPoint,
            RequiresOTP requiresOTP) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;
        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("OTP không được để trống.");
        }
        if (!verifyOtp(otp)) {
            throw new RuntimeException("OTP không hợp lệ.");
        }
        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        return "123456".equals(otp);
    }
}