package com.luv2code.aop.aspect;

import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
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

	@Around("execution(* com.luv2code.aop.service.*.getFortune(..))")
	public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

		/// print out which method we are advicing on
		String method = proceedingJoinPoint.getSignature().toShortString();
		System.out.println("\n=====>>> Executing @Around on method: " + method);

		// get begin timestamp
		long begin = System.currentTimeMillis();

		// now lets execute the method
		Object result = null;

		try {
			proceedingJoinPoint.proceed();// here proceedingJoinPoint.proceed() will execute target method
		} catch (Exception e) {
			// log the exception
			System.out.println(e.getMessage());
			
			//give user a custom message
			result = "Major accident ! But no worries , your private AOP helicopter is on the way";
		}

		// get end timestamp
		long end = System.currentTimeMillis();

		// compute duration and display it
		Long duration = end - begin;

		System.out.println("\n=====>>> Duration: " + duration / 1000.0 + " seconds");

		return result;
	}

	@After("execution(* com.luv2code.aop.dao.AccountDao.findAccounts(..))")
	public void afterFinallyFindAccountsAdvice(JoinPoint joinPoint) {

		/// print out which method we are advicing on
		String method = joinPoint.getSignature().toShortString();
		System.out.println("\n=====>>> Executing @After (finally) on method: " + method);

	}

	// add new advice @AfterThrowing for on findAccounts method
	@AfterThrowing(pointcut = "execution(* com.luv2code.aop.dao.AccountDao.findAccounts(..))", throwing = "exc")
	public void afterThrowingFindAccountsAdvice(JoinPoint joinPoint, Throwable exc) {

		/// print out which method we are advicing on
		String method = joinPoint.getSignature().toShortString();
		System.out.println("\n=====>>> Executing @AfterThrowing on method: " + method);

		// log the exception
		System.out.println("\n=====>>> The exception is: " + exc);

	}

	// add new advice for @AfterReturning on findAccounts method
	@AfterReturning(pointcut = "execution(* com.luv2code.aop.dao.AccountDao.findAccounts(..))", returning = "result")
	public void afterReturningFindAccountsAdvice(JoinPoint joinPoint, List<Account> result) {

		// print out which method we are advicing on
		String method = joinPoint.getSignature().toShortString();
		System.out.println("\n=====>>> Executing @AfterReturning on method: " + method);

		// print out the results of method call
		System.out.println("\n=====>>> result is : " + result);

		// lets post-process data......lets modify it

		// convert account name to uppercase
		convertAccountNameToUpperCase(result);
		System.out.println("\n=====>>> result is : " + result);
		// add modify,update result
		/*
		 * if(!result.isEmpty()) { Account account = result.get(0);
		 * account.setName("Rehan"); }
		 */

	}

	private void convertAccountNameToUpperCase(List<Account> result) {

		// loop through accounts
		for (Account tempAccount : result) {

			// get upper case version of name
			String upperName = tempAccount.getName().toUpperCase();

			// update name on account
			tempAccount.setName(upperName);

		}

	}

	// @Before("forDaoPackage()") // run method for package com.luv2code.aop.dao of
	// any class of any method and with any parameter
	@Before("com.luv2code.aop.aspect.PointCutExpressionUtils.forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAddvice(JoinPoint joinPoint) {

		System.out.println("\n=========>>> Executing @Before advice on addAccount()");

		// display method signature
		MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
		System.out.println("Method: " + methodSignature);

		// display method arguments
		Object[] args = joinPoint.getArgs();

		for (Object arg : args) {
			System.out.println(arg);

			if (arg instanceof Account) {

				// downcast and printAccount specific stuff
				Account account = (Account) arg;

				System.out.println("account name: " + account.getName());
				System.out.println("account level: " + account.getLevel());

			}
		}
	}

}
