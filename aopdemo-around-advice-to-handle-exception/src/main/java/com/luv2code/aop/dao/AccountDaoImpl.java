package com.luv2code.aop.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.luv2code.aop.Account;

@Repository
public class AccountDaoImpl implements AccountDao {

	private String name;

	private String serviceCode;

	@Override
	public void addAccount(Account account, boolean vipFlag) {

		System.out.println(getClass() + ": Doing my DB work: Adding an Account");
	}

	@Override
	public boolean doWork() {
		System.out.println(getClass() + " : doWork()");
		return false;
	}

	public String getName() {
		System.out.println(getClass() + " : getName()");
		return name;
	}

	public void setName(String name) {
		System.out.println(getClass() + " : setName()");
		this.name = name;
	}

	public String getServiceCode() {
		System.out.println(getClass() + " : getServiceCode()");
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		System.out.println(getClass() + " : setServiceCode()");
		this.serviceCode = serviceCode;
	}

	@Override
	public List<Account> findAccounts() {
		
		return findAccounts(false);
	}

	@Override
	public List<Account> findAccounts(boolean tripWire) {

		//for academic purpose .....simulate exception
		if (tripWire) {
			throw new RuntimeException("No soup for you!");
		}
		ArrayList<Account> myAccounts = new ArrayList<>();

		// create sample accounts
		Account account1 = new Account("John", "Silver");
		Account account2 = new Account("Madhu", "Platinum");
		Account account3 = new Account("Luca", "Gold");

		// add them to our accounts list
		myAccounts.add(account1);
		myAccounts.add(account2);
		myAccounts.add(account3);
		return myAccounts;
	}

}
