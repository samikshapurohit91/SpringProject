package com.academy.springframeworkxmlapplication;

public class Football {
	
	private String pass;

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}
	
	public void init() {
		System.out.println("Initializing Football Bean");
	}
	
	public void destroy() {
		System.out.println("Destroying Football Bean");
		
	}
	
	

}
