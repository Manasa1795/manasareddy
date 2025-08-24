package com.bankapp.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.bankapp.model.Account;
import com.bankapp.model.BankAccount;
import com.bankapp.util.Transaction;

public class AccountManager extends BankAccount implements Transaction{
	
	private static final String BANK_NAME = "ICICI";
	
	private static int accountCount;

	@Override
	public float calculateInterest() {
		return 5.5f;
	}
	
	public final String getBankName() {
		return BANK_NAME;
	}

	public static int getAccountCount() {
		return accountCount;
	}
	public void addAccount() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cgi_db", "root", "Password@1");
			Statement st = con.createStatement();
			st.executeUpdate("insert into bankaccounts values(1000,'Manasa',10000)");
			System.out.println("Account added succesfully");
			st.close();
			con.close();
		}catch (Exception e) {
			System.err.println(e);
		}
	}
	
	public void displayAccountDetails() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cgi_db", "root", "Password@1");
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from bankaccounts");
			System.out.println("Bank account details fetched succesfully");
			Account account = new Account();
			while(rs.next()) {
				
				account.setAccountNumber(rs.getInt(1));
				account.setAccountHolderName(rs.getString(2));
				account.setBalance(rs.getFloat(3));
				
				System.out.println("account no:" + account.getAccountNumber());
				System.out.println("account name:" + account.getAccountHolderName());
				System.out.println("balance:" + account.getBalance());
			}
			st.close();
			con.close();
		}catch (Exception e) {
			System.err.println(e);
		}
	}

	@Override
	public void deposit() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cgi_db", "root", "Password@1");
			PreparedStatement st = null;
			String sql = "update bankaccounts set balance = ? where accountNo = 1000";
			st = con.prepareStatement(sql);
			st.setFloat(1, 20000);
			int updatedRows = st.executeUpdate();
			if(updatedRows > 0) {
				System.out.println("cash deposited into account succesfully");
			} else {
				System.out.println("error while depositing cash");
			}
			st.close();
			con.close();
		}catch (Exception e) {
			System.err.println(e);
		}
	}

	@Override
	public void withdraw() {
		
	}
}
