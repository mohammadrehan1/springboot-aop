package com.luv2code.aop.dao;

import com.luv2code.aop.Account;

public interface AccountDao {

	void addAccount(Account account, boolean vipFlag);
	
	boolean doWork();
}
