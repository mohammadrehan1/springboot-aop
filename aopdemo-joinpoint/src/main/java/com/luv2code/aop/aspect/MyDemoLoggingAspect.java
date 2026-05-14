package com.luv2code.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.luv2code.aop.Account;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

	// this is where we add all of our related advices for logging

	// lets start with an @Before advice

	// @Before("forDaoPackage()") // run method for package com.luv2code.aop.dao of
	// any class of any method and with any parameter
	@Before("com.luv2code.aop.aspect.PointCutExpressionUtils.forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAddvice(JoinPoint joinPoint) {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");
		
		//display method signature
		MethodSignature methodSignature = (MethodSignature)joinPoint.getSignature();
		System.out.println("Method: "+methodSignature);
		
		//display method arguments
		Object[] args = joinPoint.getArgs();
		
		for(Object arg:args) {
			System.out.println(arg);
			
			if(arg instanceof Account) {
				
				//downcast and printAccount specific stuff
				Account account = (Account) arg;
				
				System.out.println("account name: "+account.getName());
				System.out.println("account level: "+account.getLevel());
				
			}
		}
	}

}
