package com.luv2code.aop.dao;

import org.springframework.stereotype.Repository;

import com.luv2code.aop.Account;

@Repository
public class AccountDaoImpl implements AccountDao {

	@Override
	public void addAccount(Account account, boolean vipFlag) {
		
		System.out.println(getClass()+": Doing my DB work: Adding an Account");
	}

	@Override
	public boolean doWork() {
		System.out.println(getClass()+" : doWork()");
		return false;
	}

}
