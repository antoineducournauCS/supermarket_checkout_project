package com.supermarket.model;

public class Customer {
	private String firstName;
	private String surname;
	private  int id;
	private Plan plan;
	static int lastId = 0;
	
	public Customer(String firstName, String surname) {
		this.firstName = firstName;
		this.surname = surname;
		this.plan = new NormalPlan();
		this.id = lastId + 1;
		lastId++;
	}
	
	public String getFirstName() {return firstName;}
	public String getSurname() {return surname;}
	public int getId() {return id;}
	public Plan getPlan() {return plan;}
	public void setPlan(Plan newPlan) {
		this.plan = newPlan;
	}
}
