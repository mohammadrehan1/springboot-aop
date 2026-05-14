package com.luv2code.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

//for only pointcuts class don't need @Aspect
@Aspect
public class PointCutExpressionUtils {

	@Pointcut("execution(* com.luv2code.aop.dao.*.*(..))")
	public void forDaoPackage() {
	}

	// create pointcut for setter method
	@Pointcut("execution(* com.luv2code.aop.dao.*.get*(..))")
	public void getter() {
	}

	// create pointcut for setter method
	@Pointcut("execution(* com.luv2code.aop.dao.*.set*(..))")
	public void setter() {
	}

	// create pointcut (combine pointcuts here) : include package ...exclude
	// getter/setter
	@Pointcut("forDaoPackage() && !(getter() || setter())")
	public void forDaoPackageNoGetterSetter() {
	}
}
