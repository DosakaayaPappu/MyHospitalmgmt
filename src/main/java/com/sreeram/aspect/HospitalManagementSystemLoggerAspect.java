package com.sreeram.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class HospitalManagementSystemLoggerAspect {

	Logger logger = LoggerFactory.getLogger(HospitalManagementSystemLoggerAspect.class);

	@Around("execution(* com.sreeram..*(..)) && !within(com.sreeram.security.JwtAuthFilter)")
	public Object getLogService(ProceedingJoinPoint joinPoint) throws Throwable {
		String methodName = joinPoint.getSignature().getName();
		logger.info("THE METHOD CALLED IS :{}", methodName);
		try {

			Object result = joinPoint.proceed();
			if (result == null) {
				System.out.println("METHOD " + methodName + " EXECUTED SUCCESSFULLY (void return)");
			} else {
				System.out.println("METHOD " + methodName + " RETURNED: " + result);
			}
			return result;
		} catch (Throwable e) {
			System.err.println("METHOD " + methodName + " FAILED WITH ERROR: " + e.getMessage());
			throw e; 
		}
	}
}
