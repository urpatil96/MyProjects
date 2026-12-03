package com.java.sms.service;

import java.sql.SQLException;
import java.util.List;

import com.java.sms.beans.Student;
import com.java.sms.controler.StudentDoaImpl;

public class StudentService {

	public void add(Student student) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		System.out.println("Inside in the StudentService #Add Method");
		System.out.println(student);
		StudentDoaImpl doaImpl = new StudentDoaImpl();
		doaImpl.insert(student);
	}

	public static Student searchStudent(int student1Id) throws SQLException, ClassNotFoundException {

		System.out.println("Inside in the StudentService #Search Method");
		System.out.println(student1Id);
		StudentDoaImpl doaImpl = new StudentDoaImpl();
		return doaImpl.searchStudentData(student1Id);

	}

	public static Student updateStudent(Student studentToUpdate) throws SQLException, ClassNotFoundException { // TODO Auto-generated method stub
		System.out.println("Inside in the StudentService #update Method");
		System.out.println(studentToUpdate);
		StudentDoaImpl doaImpl = new StudentDoaImpl();
		return doaImpl.updateStudent(studentToUpdate);

	}

	public void deleteDelete(int id) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		System.out.println("Inside in the StudentService #Delete Method");
		System.out.println(id);
		StudentDoaImpl doaImpl = new StudentDoaImpl();
		doaImpl.deleteStudent(id);
	}

	
	public List<Student> showAllStudent() throws SQLException, ClassNotFoundException{
		// TODO Auto-generated method stub
		System.out.println("Inside in the StudentService #Show all Method");
		StudentDoaImpl doaImpl = new StudentDoaImpl();
		return doaImpl.showAllStudent();
		
	}

}
