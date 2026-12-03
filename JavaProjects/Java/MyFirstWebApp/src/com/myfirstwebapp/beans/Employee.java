package com.myfirstwebapp.beans;

public class Employee {
	
	private int employeeId;
	private String employeeFirstName;
	private String employeeMiddleName;
	private String employeeLastName;
	private long employeeContact;
	private String employeeEmail;
	private String EmployeeAddress;

	public Employee(int employeeId, String employeeFirstName, String employeeMiddleName, String employeeLastName,
			long employeeContact, String employeeEmail, String employeeAddress) {
		super();
		this.employeeId = employeeId;
		this.employeeFirstName = employeeFirstName;
		this.employeeMiddleName = employeeMiddleName;
		this.employeeLastName = employeeLastName;
		this.employeeContact = employeeContact;
		this.employeeEmail = employeeEmail;
		EmployeeAddress = employeeAddress;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeFirstName() {
		return employeeFirstName;
	}

	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}

	public String getEmployeeMiddleName() {
		return employeeMiddleName;
	}

	public void setEmployeeMiddleName(String employeeMiddleName) {
		this.employeeMiddleName = employeeMiddleName;
	}

	public String getEmployeeLastName() {
		return employeeLastName;
	}

	public void setEmployeeLastName(String employeeLastName) {
		this.employeeLastName = employeeLastName;
	}

	public long getEmployeeContact() {
		return employeeContact;
	}

	public void setEmployeeContact(long employeeContact) {
		this.employeeContact = employeeContact;
	}

	public String getEmployeeEmail() {
		return employeeEmail;
	}

	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}

	public String getEmployeeAddress() {
		return EmployeeAddress;
	}

	public void setEmployeeAddress(String employeeAddress) {
		EmployeeAddress = employeeAddress;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeFirstName=" + employeeFirstName
				+ ", employeeMiddleName=" + employeeMiddleName + ", employeeLastName=" + employeeLastName
				+ ", employeeContact=" + employeeContact + ", employeeEmail=" + employeeEmail + ", EmployeeAddress="
				+ EmployeeAddress + "]";
	}


}
