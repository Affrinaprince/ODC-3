package com.cts.autowireexample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Teacher {
	private Cohort coh;

	public Cohort getCoh() {
		return coh;
	}
    @Autowired
    @Qualifier("cohort2")
	public void setCohort1(Cohort coh) {
	 System.out.println("Autowired by setter injection");
		this.coh = coh;
	}

	@Override
	public String toString() {
		return "Teacher [coh=" + coh + "]";
	}

	public Teacher(Cohort coh) {
		super();
		System.out.println("Autowired by parameterized construction");
		this.coh = coh;
	}

	public Teacher() {
		super();
		// TODO Auto-generated constructor stub
	}
    void init() {
    	System.out.println("Init method is invoked()");
    }
    void destroy() {
    	System.out.println("Destroy method is invoked");
    }
}
