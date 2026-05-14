package com.luv2code.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

	// this is where we add all of our related advices for logging

	// lets start with an @Before advice

	// @Before("forDaoPackage()") // run method for package com.luv2code.aop.dao of
	// any class of any method and with any parameter
	@Before("com.luv2code.aop.aspect.PointCutExpressionUtils.forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAddvice() {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");
	}

}
