/**
 * 
 */
package com.java.sms.controler;

import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.java.sms.beans.Student;
import com.java.sms.dbconnection.DatabaseConnection;

/**
 * @author umpatil
 *
 */
public class StudentDoaImpl {

	/**
	 * @param student
	 * @throws SQLException
	 * Perform Add Operation 
	 * @throws ClassNotFoundException 
	 */
	public void insert(Student student) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		System.out.println("Inside of Doa Implementation Class Insert() Method");
		Connection connection = DatabaseConnection.getConnection();
		Statement statement = connection.createStatement();
		String query = "insert into Student values(" + student.getStudentId() + "," + "'" + student.getStudentName()
				+ "'," + "" + student.getStudentContact() + ")";
		System.out.println("Query is " + query);
		statement.execute(query);
		//if (isInserted == true) {
			System.out.println("Student Details Added Successfully. ");
	}

	  public Student searchStudentData(int student1Id) throws SQLException, ClassNotFoundException { // TODO
		  //Auto-generated method stub
		  Student student = null;
		  System.out.println("Inside of Doa Implementation Class Search() Method");
		  Connection connection = DatabaseConnection.getConnection(); 
		  Statement statement = connection.createStatement(); 
		  String query ="select *from Student where studentId="+student1Id;
		  System.out.println("Query is " + query); 
		  ResultSet resultSet = statement.executeQuery(query);
		  while(resultSet.next()) {
		  System.out.println("inside result set"); 
		  int studentId = resultSet.getInt(1);
		  String studentName = resultSet.getString(2);
		  long studentContact = resultSet.getLong(3); 
		  student = new Student(studentId, studentName,studentContact);
		  break; 
		  } 
		  return student;
		  }
	  
	  

	public void deleteStudent(int id) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
			System.out.println("Inside of Doa Implementation class delete() method");
			Connection connection = DatabaseConnection.getConnection(); 
			Statement statement = connection.createStatement();
			System.out.println("Student ID :" + id);
			String query = "delete from Student where studentId = " + id;
			System.out.println(query);
			
			int record=statement.executeUpdate(query);
			if(record!=0)
			System.out.println("Record deleted successfully");
			else
				System.out.println("ID not found");
		
	}

	

	public Student updateStudent(Student studentToUpdate) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		System.out.println("Inside of Doa Implementation class update() method");
		Connection connection = DatabaseConnection.getConnection(); 
		Statement statement = connection.createStatement();
		String query = "UPDATE Student SET studentName='" + studentToUpdate.getStudentName()+ "',studentContact = "+studentToUpdate.getStudentContact()+
				" where studentId =" + studentToUpdate.getStudentId();
		System.out.println(query);
		statement.executeUpdate(query);
		System.out.println("Student Details Updated Successfully.");
		return null;
	}

	public List<Student> showAllStudent() throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		List<Student> studentlist = new ArrayList<Student>();
		//fetching details
		System.out.println("Inside of Doa Implementation class ShowAllStudent() method");
		Connection connection = DatabaseConnection.getConnection(); 
		Statement statement = connection.createStatement();
		String query = "select *from student order by studentId ASC";
		System.out.println(query);
		ResultSet resultSet = statement.executeQuery(query);
		while (resultSet.next()) {
			System.out.println("inside result set");
			int studentId = resultSet.getInt("studentId");
			String studentName = resultSet.getString("studentName");
			long studentContact = resultSet.getLong("studentContact");
			
			Student student = new Student(studentId, studentName, studentContact);
			
			// Add the student object to Collection i.e. list
			studentlist.add(student);
		}
		// return the list
		return studentlist;
	}

	

}
