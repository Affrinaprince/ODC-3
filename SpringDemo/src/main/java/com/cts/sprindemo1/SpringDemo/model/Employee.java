package com.cts.sprindemo1.SpringDemo.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee {
	private String name ;
	private List<String> number;
	private Set<String> location;
	private Map<String,String> strength;
	public void setName(String name) {
		this.name = name;
	}
	public void setNumber(List<String> number) {
		this.number = number;
	}
	public void setLocation(Set<String> location) {
		this.location = location;
	}
	public void setStrength(Map<String, String> strength) {
		this.strength = strength;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", number=" + number + ", location=" + location + ", strength=" + strength
				+ "]";
	}
	
	

}
