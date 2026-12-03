package com.java.problem;

import java.time.LocalDate;

public class Employee22 implements Comparable<Employee22> {
 
    private Long id;
    private String name;
    private LocalDate dob;
 
    public Employee22(Long id, String name, LocalDate dob) {
        super();
        this.id = id;
        this.name = name;
        this.dob = dob;
    }
     
    @Override
    public int compareTo(Employee22 o) {
        return this.getId().compareTo(o.getId());
    }
 
    //Getters and Setters
 
    private LocalDate getId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", dob=" + dob + "]";
    }

	public Object getName() {
		// TODO Auto-generated method stub
		return null;
	}
}