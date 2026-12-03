package com.java.arraylist;

public class Employee {

	int eId;
	String eName;
	float salary;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int eId, String eName, float salary) {
		super();
		this.eId = eId;
		this.eName = eName;
		this.salary = salary;
	}

	public int geteId() {
		return eId;
	}

	public void seteId(int eId) {
		this.eId = eId;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", eName=" + eName + ", salary="
				+ salary + "]";
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (obj == null)
			return false;

		if (this == obj)
			return true;

		if (this.getClass() == obj.getClass()) {
			Employee tempEmployee = (Employee) obj;
			if (this.geteId() == tempEmployee.geteId()
					&& this.geteName().equals(tempEmployee.geteName()))
				return true;

		}
		return false;
	}

}
