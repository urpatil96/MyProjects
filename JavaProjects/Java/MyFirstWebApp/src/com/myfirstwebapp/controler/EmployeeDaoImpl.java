package com.myfirstwebapp.controler;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import java.sql.SQLException;

import com.myfirstwebapp.beans.Employee;
import com.myfirstwebapp.dbconnection.DatabaseConnection;

public class EmployeeDaoImpl {

	public void saveEmployee(Employee employee) throws SQLException  {
		// TODO Auto-generated method stub
		
		System.out.println("Inside Employee DaoImpl saveEmployee() method");
		Connection connection = DatabaseConnection.getConnection();
		System.out.println("DOne Connection");
		Statement statement = connection.createStatement();
		Statement s = connection.createStatement();
		
		System.out.println("DOne Connection 2");

		String query = "INSERT INTO EMPLOYEE values(" + employee.getEmployeeId() + ", " + "'" + employee.getEmployeeFirstName() + "', "
				+ "'" + employee.getEmployeeMiddleName() + "', " + "'" + employee.getEmployeeLastName() + "', " + ""
				+ employee.getEmployeeContact() + "," + "'" + employee.getEmployeeEmail() + "', " + "'" + employee.getEmployeeAddress() + "') ";
		System.out.println("Query : " + query);
		boolean isInserted = statement.execute(query);
		if(isInserted==false){
			System.out.println("Employee Details Add Successfully. ");
		}else
			System.out.println("Employee Data Not Inserted");
			
	}

	/*
	 * public Employee seachEmployee(int empid) throws SQLException { // TODO
	 * Auto-generated method stub Employee employee = null;
	 * System.out.println("Inside EmployeeDaoImpl #searchEmployee method");
	 * Connection connection = DatabaseConnection.getConnection(); Statement
	 * statement = connection.createStatement();
	 * 
	 * String query = "SELECT * FROM Employee where id = " + empid;
	 * System.out.println(query); // "select * from myDatabase.myTable where name ="
	 * + "'" + name + "'" ResultSet resultSet = statement.executeQuery(query); while
	 * (resultSet.next()) { System.out.println("inside result set"); int employeeId
	 * = resultSet.getInt("id"); String employeefirstName =
	 * resultSet.getString("firstName"); String employeemiddleName =
	 * resultSet.getString("middleName"); String employeelastName =
	 * resultSet.getString("lastName"); long employeecontact =
	 * resultSet.getLong("contact"); String employeeemail =
	 * resultSet.getString("email"); String employeeaddress =
	 * resultSet.getString("address");
	 * 
	 * employee = new Employee(employeeId, employeefirstName, employeemiddleName,
	 * employeelastName, employeecontact, employeeemail, employeeaddress); break; }
	 * return employee; }
	 */

	public void deleteEmployee(int empid) throws SQLException {
		// TODO Auto-generated method stub
		System.out.println("Inside EmployeeDaoImpl# deletEmployee method");
		Connection connection = DatabaseConnection.getConnection();
		Statement statement = connection.createStatement();
		System.out.println("Employee ID :" + empid);
		String query = "delete from Employee where id = " + empid;
		System.out.println(query);
		int rec = statement.executeUpdate(query);
		if(rec!=0)
		System.out.println("Record deleted successfully");
		else
		System.out.println("Employee is not present in database.");

	}

}
