package com.luv2code.aop.dao;

import org.springframework.stereotype.Repository;

@Repository
public class MembershipDaoImpl implements MembershipDao {

	@Override
	public boolean addSillyMember() {
		
		System.out.println(getClass()+": Doing my DB work: Adding a Membership Account");

		return true;
	}

	@Override
	public void goToSleep() {
		System.out.println(getClass()+": I am going to sleep now!");
		
	}

}
