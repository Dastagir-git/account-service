package com.order.orderService.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Aspect
@Slf4j
public class LoggingAdvice {
	
	@Pointcut("execution(* com.order.orderService.controller.*.*(..))")
	public void allOrderController() {
		
	}
	
	@Around("allOrderController()")
	public Object printLogs(ProceedingJoinPoint point) throws Throwable {
		log.info("Entry : method : {} :: {}", point.getSignature().getDeclaringType(),point.getSignature().getName());
		Object object=point.proceed();
		log.info("Exit : method : {} :: {}", point.getSignature().getDeclaringType(),point.getSignature().getName());
		return object;
	}
}
