package com.bankapp;

import com.bankapp.service.AccountManager;

public class MainClass {

	public static void main(String[] args) {
		AccountManager acMgr = new AccountManager();
		System.out.println("Bank name is :"+acMgr.getBankName());
		System.out.println("Interest rate is :"+acMgr.calculateInterest());
		
		acMgr.addAccount();
		
		acMgr.displayAccountDetails();
		
		acMgr.deposit();

	}
	
	

}
