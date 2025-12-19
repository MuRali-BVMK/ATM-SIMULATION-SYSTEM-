package com.oops.Atm;

import java.util.Scanner;

public class ICICI implements Bank{

	private User user;
	 Scanner scn =new  Scanner(System.in);
	public ICICI(User u) {
		this.user=u;
		
		System.out.println(user.getName()+" welcome user !!!");
	}
	 
	@Override
	public void changepin() {
		System.out.println("enter your old  password");
		String oldpassword = scn.nextLine();
		if(user.getPassword().equals(oldpassword)) {
			System.out.println("enter your new password");
			String newpassword = scn.nextLine();
			user.setPassword(newpassword);
		    System.out.println(" you password is chages from "+oldpassword+" to "+user.getPassword());
			System.out.println("your is changed Successfully !!!!");
			
		}
		else {
			System.out.println("enter the valid password !!!");
		}
		
	}

	@Override
	public void deposite(double amount) {
		if(amount<=0) {
			System.out.println("enter the valid amount !!!");
			
		}
		else {
			double current = user.getBalance();
			user.setBalance(current+amount);
			System.out.println("your amount : "+amount+" is deposited successfully");
			checkbalance();
		}
		
	}

	@Override
	public void withdraw(double amount) {
		if(amount<=0) {
			System.out.println("your amount is : "+amount+" Not valid !!");
		}
		else if(amount>user.getBalance()) {
			System.out.println("Infficuent Funds !!!");
		}
		else {
			double balance = user.getBalance();
			user.setBalance(balance-amount);
			System.out.println("your amount is : "+amount+" withdraw succesfully ");
		}
		
	}

	@Override
	public void checkbalance() {
		System.out.println(" your Blance is : "+user.getBalance());
		
	}

}
