package com.java.sms.impl;


import java.util.List;
import java.util.Scanner;

import com.java.sms.beans.Student;
import com.java.sms.exception.CustomeException;
import com.java.sms.service.StudentService;

public class StudentMain {

	private static StudentService studentService = new StudentService();

	public static void main(String[] args) throws CustomeException {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

		try {
			while (true) {
				System.out.println("-------------------------");
				System.out.println("Student Management System");
				System.out.println("-------------------------");
				System.out.println("..Student Operation Menu..");
				System.out.println("1 : Add Student Data");
				System.out.println("2 : Search Student Data");
				System.out.println("3 : Update Student Data");
				System.out.println("4 : Delete Student Data");
				System.out.println("5 : ShowAll Student Data");
				System.out.println("6 : Exit Form Menu");
				System.out.println(" Enter the Menu Number ");
				int choice = scanner.nextInt();
				switch (choice) {
				case 1:
					//System.out.println("Enter the Student Info \n");
					System.out.println("Enter the Student Id :");
					int studentId = scanner.nextInt();
					System.out.println("Enter the Student Name :");
					String studentName = scanner.next();
					System.out.println("Enter the Student Contact :");
					long studentContact = scanner.nextLong();
					Student student = new Student(studentId, studentName, studentContact);
					studentService.add(student);
					break;
				case 2:
					System.out.println("Enter The Student ID to Which you want ot Search");
					int student1Id = scanner.nextInt();
					//Search Student ID
					Student studentSearch = studentService.searchStudent(student1Id);
					if (null != studentSearch)
						System.out.println(studentSearch);
					else
						System.out.println("Student Id not found");
					break;
				case 3:
					System.out.println("Enter The Student ID to Which you want ot Update");
					int studentIdToUpdate = scanner.nextInt();
					//Search Student ID
					Student studentToUpdate = studentService.searchStudent(studentIdToUpdate);
					// If Student Found, show student details. If student not found, log message.

					if(studentToUpdate == null)
					{
						System.out.println("Student Id = "+studentToUpdate+" Not Found");
					}
					else
						// Print The details of Employee
						System.out.println(studentToUpdate);
						// Ask customer updated information
						System.out.println("Enter the Student Name :");
						String studentNameToUpdate = scanner.next();
						studentToUpdate.setStudentName(studentNameToUpdate);

						System.out.println("Enter the student  Contact :");
						long studentcontactToUpdate = scanner.nextLong();
						studentToUpdate.setStudentContact(studentcontactToUpdate);
						studentService.updateStudent(studentToUpdate);
						
					break;
				case 4:
					System.out.println("Delete Student");
					System.out.println("Enter the Student ID to delete the Details :");
					int id = scanner.nextInt();
					studentService.deleteDelete(id);
					break;
				case 5:
					System.out.println("ShowAll Student");

					List<Student> list = studentService.showAllStudent();
					for (Student student2 : list) {
						System.out.println("Employee details:" + student2);
					}
					break;
					
				case 6:
					System.out.println("Exit form Student Management System ");
					System.exit(0);
					scanner.close();
					break;
				default:
					System.out.println("Enter the correct Choice ");
					break;
				}
			}
		} catch (Exception e) {
			e.getStackTrace();
			e.printStackTrace();
			// throw new CustomeException("Input Mismatch Exception");
		}
	}

}
