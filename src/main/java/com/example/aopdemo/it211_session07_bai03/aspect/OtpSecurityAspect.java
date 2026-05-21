package com.example.aopdemo.it211_session07_bai03.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(com.example.aopdemo.it211_session07_bai03.annotation.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = (args != null && args.length > 0) ? (String) args[args.length - 1] : null;

        if (otp == null || otp.trim().isEmpty()) {
            return "Lỗi bảo mật: OTP không được để trống";
        }

        if (!"123456".equals(otp)) {
            return "Lỗi bảo mật: Sai mã OTP";
        }

        return joinPoint.proceed();
    }
}
