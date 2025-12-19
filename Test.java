package com.oops.Atm;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		User u1 = new User(1,"Dhoni", 1000, "dhoni@", "7777777");
		User u2 = new User(2,"Srikanth sir", 1000, "sri5@", "555");
		
		Scanner scn =new  Scanner(System.in);
		System.out.println("enter you username !!");
		String username = scn.nextLine();
		System.out.println("enter you password !!");
		String password = scn.nextLine();
		if(username.equals(u2.getUsername())&&password.equals(u2.getPassword())) {
			
			Bank bank1 = new ICICI(u2);
			boolean status=true;
			
			while(status) {
				System.out.println("1.check balance\n 2.change Pin\n 3.withdraw \n 4.depsoite \n 5.exit ");
			int option = scn.nextInt();
				
				switch (option) {
				case 1: {
					bank1.checkbalance();	
					break;
				}
				case 2:{
					bank1.changepin();
					break;
				}
				case 3:{
					
					System.out.println("enter you amount for withdraw !!");
					double double1 = scn.nextDouble();
					bank1.withdraw(double1);
					break;
				}
				case 4:{
					System.out.println("enter you amount for withdraw !!");
					double double1 = scn.nextDouble();
					bank1.deposite(double1);
					break;
				}
				case 5:{
					System.out.println("thank you for visting ::::");
					status=false;
					break;
				}
				default:{
					System.out.println("eter the valid option");
				}
			}
				System.out.println("-------------------------------------------");
			}
		}else {
			System.out.println("enter valid deatils ");
		}
		}
	
}
