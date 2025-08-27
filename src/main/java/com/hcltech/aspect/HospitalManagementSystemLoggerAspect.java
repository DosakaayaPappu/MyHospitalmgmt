package com.hcltech.aspect;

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
	@Around("execution(* com.hcltech.service..*Impl.*(..))")
	public Object LogServiceImpl(ProceedingJoinPoint joinPoint) throws Throwable {
		String methodName = joinPoint.getSignature().getName();
		Object result = null;
		logger.info("method is called :{}", methodName);
		
		try {
			result = joinPoint.proceed();
			logger.info("method {} is successfully returned with {}", methodName, result);
		}
		catch(Throwable e) {
			logger.error("exception is from methodName :{} The message is {}", methodName, e.getMessage());
			throw e;
		}
		return result;
	}
}
