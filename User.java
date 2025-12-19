package com.oops.Atm;

public class User {

	private long id;
	private String name;
	private double balance=0;
	private String username;
	private String password;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public User(long id, String name, double balance, String username, String password) {
		super();
		this.id = id;
		this.name = name;
		this.balance = balance;
		this.username = username;
		this.password = password;
	}
	public User() {}
	
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", balance=" + balance + ", username=" + username + ", password="
				+ password + "]";
	}
	
	
}
