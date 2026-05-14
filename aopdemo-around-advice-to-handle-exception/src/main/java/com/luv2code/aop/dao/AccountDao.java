package com.luv2code.aop.dao;

import java.util.List;

import com.luv2code.aop.Account;

public interface AccountDao {

	void addAccount(Account account, boolean vipFlag);

	boolean doWork();

	public String getName();

	public void setName(String name);

	public String getServiceCode();

	public void setServiceCode(String serviceCode);
	
	List<Account> findAccounts();

	List<Account> findAccounts(boolean tripWire);
}
