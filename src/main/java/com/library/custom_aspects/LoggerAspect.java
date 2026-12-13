package com.library.custom_aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect //to declare a class containing cross cutting concerns//to declare a spring bean
@Component
@Slf4j
public class LoggerAspect {
	/*
	 * Log every incoming request before it reaches any of the rest controllers for this backend application
	 */
	@Before("execution (* com.library.controller.*.*(..))")
	public void logMe(JoinPoint joinPoint) {
		log.info("!!!!!Using Before Advice to intercept any request {} !!!!",joinPoint);
	}

}
