package com.myfirstwebapp.service;

import java.sql.SQLException;

import com.myfirstwebapp.beans.Employee;
import com.myfirstwebapp.controler.EmployeeDaoImpl;

public class EmployeeService {

	public void insert(Employee employee) throws SQLException {
		// TODO Auto-generated method stub
		
		System.out.println("Inside Employee Service insert() method");
		System.out.println(employee);
		EmployeeDaoImpl employeeDaoImpl = new EmployeeDaoImpl();
		employeeDaoImpl.saveEmployee(employee);
	}

	/*
	 * public Employee searchEmployee(int empid) throws SQLException { // TODO
	 * Auto-generated method stub
	 * System.out.println("Inside EmployeeService#searchEmployee method");
	 * System.out.println(empid); EmployeeDaoImpl employeeDaoImpl = new
	 * EmployeeDaoImpl(); return employeeDaoImpl.seachEmployee(empid);
	 * 
	 * }
	 */

	public void deleteEmployee(int empid) throws SQLException {
		// TODO Auto-generated method stub
		System.out.println("Inside EmployeeService #deleteEmployee method");
		System.out.println(empid);
		EmployeeDaoImpl employeeDaoImpl = new EmployeeDaoImpl();
		employeeDaoImpl.deleteEmployee(empid);
	} 

}
