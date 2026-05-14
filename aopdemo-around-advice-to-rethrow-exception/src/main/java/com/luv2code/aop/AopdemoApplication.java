package com.luv2code.aop;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jmx.JmxAutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.luv2code.aop.dao.AccountDao;
import com.luv2code.aop.dao.MembershipDao;
import com.luv2code.aop.service.TrafficFortuneService;

@SpringBootApplication(exclude = JmxAutoConfiguration.class)
public class AopdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopdemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDao accountDao, TrafficFortuneService fortuneService,
			MembershipDao membershipDao) {

		return runner -> {
			// demoTheBeforAdvice(accountDao, membershipDao);

			// demoTheAfterReturningAdvice(accountDao);

			// demoTheAfterThrowingAdvice(accountDao);

			// demoTheAfterAdvice(accountDao);
			// demoTheAroundAdvice(fortuneService);
			//demoTheAroundAdviceHandleException(fortuneService);
			demoTheAroundAdviceRethrowException(fortuneService);
		};
	}

	private void demoTheAroundAdviceRethrowException(TrafficFortuneService fortuneService) {
		
		System.out.println("\n\nMain Program: demoTheAroundAdviceRethrowException");

		System.out.println("Calling getFortune()");
		boolean tripWire = true;

		String data = fortuneService.getFortune(tripWire);

		System.out.println("\nMy fortune is: " + data);

		System.out.println("Finished");
		
	}

	private void demoTheAroundAdviceHandleException(TrafficFortuneService fortuneService) {

		System.out.println("\n\nMain Program: demoTheAroundAdviceHandleException");

		System.out.println("Calling getFortune()");
		boolean tripWire = true;

		String data = fortuneService.getFortune(tripWire);

		System.out.println("\nMy fortune is: " + data);

		System.out.println("Finished");

	}

	private void demoTheAroundAdvice(TrafficFortuneService fortuneService) {

		System.out.println("\n\nMain Program: demoTheAroundAdvice");

		System.out.println("Calling getFortune()");

		String data = fortuneService.getFortune();

		System.out.println("\nMy fortune is: " + data);

		System.out.println("Finished");

	}

	private void demoTheAfterAdvice(AccountDao accountDao) {

		// call method to find accounts
		List<Account> accounts = null;

		try {
			// add a boolean flag to simulate exception
			boolean tripWire = false;

			accounts = accountDao.findAccounts(tripWire);

		} catch (Exception e) {

			System.out.println("\n\nMain Program: ...caught exception: " + e);
		}

		// display the accounts
		System.out.println("\n\nMain Program: demoTheAfterAdvice");
		System.out.println("------");

		System.out.println(accounts);
		System.out.println("\n");

	}

	private void demoTheAfterThrowingAdvice(AccountDao accountDao) {

		// call method to find accounts
		List<Account> accounts = null;

		try {
			// add a boolean flag to simulate exception
			boolean tripWire = true;

			accounts = accountDao.findAccounts(tripWire);

		} catch (Exception e) {

			System.out.println("\n\nMain Program: ...caught exception: " + e);
		}

		// display the accounts
		System.out.println("\n\nMain Program: demoTheAfterReturningAdvice");
		System.out.println("------");

		System.out.println(accounts);
		System.out.println("\n");

	}

	private void demoTheAfterReturningAdvice(AccountDao accountDao) {

		// call method to find accounts
		List<Account> accounts = accountDao.findAccounts();

		// display the accounts
		System.out.println("\n\nMain Program: demoTheAfterReturningAdvice");
		System.out.println("------");

		System.out.println(accounts);
		System.out.println("\n");

	}

	private void demoTheBeforAdvice(AccountDao accountDao, MembershipDao membershipDao) {

		Account account = new Account();
		account.setName("Madhu");
		account.setLevel("Platinum");

		accountDao.addAccount(account, true);
		accountDao.doWork();

		// call setter and getter methods
		accountDao.setName("foobar");
		accountDao.setServiceCode("silver");

		String name = accountDao.getName();
		String serviceCode = accountDao.getServiceCode();

		// call membershipdao business method
		membershipDao.addSillyMember();
		membershipDao.goToSleep();

	}

}
