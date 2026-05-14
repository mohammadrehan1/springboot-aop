package com.luv2code.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {

	// this is where we add all of our related advices for logging

	// lets start with an @Before advice

	// Run below method BEFORE - target object method : "public void addAccount()"
	// called
	// in @Before parameter called point cut
// it will run of all addAccount() method in any class
	/*
	 * @Before("execution(public void addAccount())") public void
	 * beforeAddAccountAdvice() {
	 * 
	 * System.out.println("\n=========>>> Executing @Before advice on addAccount()"
	 * ); }
	 */

	// it will run for addAccount() method in AccountDao class
	/*
	 * @Before("execution(public void com.luv2code.aop.dao.AccountDao.addAccount())"
	 * ) public void beforeAddAccountAddvice() {
	 * 
	 * System.out.println("\n=========>>> Executing @Before advice on addAccount()"
	 * ); }
	 */

	// it will run for all add() method in any class
	//@Before("execution(public void add*())")
	//@Before("execution(void add*())")//it will run for all add() method which has void return type
	//@Before("execution(* add*())")//it will run for all add() method which has any return type
	//@Before("execution(* add*(com.luv2code.aop.Account))")//it will run method which exactly match paramater
	//@Before("execution(* add*(Account))")//it will give error(Account [Xlint:invalidAbsoluteTypeName]) because we remove qualified name from here
	//@Before("execution(* add*(com.luv2code.aop.Account))")//it will run method which exactly match paramater
	//@Before("execution(* add*(com.luv2code.aop.Account, ..))")// here in paramater .. means match on any no. of arguments
	//@Before("execution(* add*(..))")//it run for any method starting with add of any no. of arguments (with zero or more arguments of any type)
	@Before("execution(* com.luv2code.aop.dao.*.*(..))")//run method for package com.luv2code.aop.dao of any class of any method  and with any parameter
	public void beforeAddAccountAddvice() {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");
	}

	@Before("execution(public void updateAccount())")
	public void beforeUpdateAccountAdvice() {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");
	}
}
