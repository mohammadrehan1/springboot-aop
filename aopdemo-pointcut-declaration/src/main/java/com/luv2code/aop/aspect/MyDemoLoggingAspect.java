package com.luv2code.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {

	// this is where we add all of our related advices for logging

	// lets start with an @Before advice

	@Pointcut("execution(* com.luv2code.aop.dao.*.*(..))")
	private void forDaoPackage() {
	}

	// create pointcut for setter method
	@Pointcut("execution(* com.luv2code.aop.dao.*.get*(..))")
	private void getter() {
	}

	// create pointcut for setter method
	@Pointcut("execution(* com.luv2code.aop.dao.*.set*(..))")
	private void setter() {
	}

	// create pointcut (combine pointcuts here) : include package ...exclude
	// getter/setter
	@Pointcut("forDaoPackage() && !(getter() || setter())")
	private void forDaoPackageNoGetterSetter() {
	}

	//@Before("forDaoPackage()") // run method for package com.luv2code.aop.dao of any class of any method and with any parameter
	@Before("forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAddvice() {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");
	}

	//@Before("forDaoPackage()")
	@Before("forDaoPackageNoGetterSetter()")
	public void performApiAnalytics() {
		System.out.println("\n=========>>> Performing Api analytics");
	}

}
