package com.cts.autowireexample;


public class Cohort {
	private String id;
	private String name;
	
	
	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	@Override
	public String toString() {
		return "cohort [id=" + id + ", name=" + name + "]";
	}


	public Cohort(String id, String name) {
		super();
		System.out.println("From cohort's constructor");
		this.id = id;
		this.name = name;
	}


	public Cohort() {
		super();
		// TODO Auto-generated constructor stub
	}


	
}
