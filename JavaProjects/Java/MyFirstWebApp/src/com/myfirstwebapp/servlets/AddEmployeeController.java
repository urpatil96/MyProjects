package com.myfirstwebapp.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.myfirstwebapp.beans.Employee;
import com.myfirstwebapp.service.EmployeeService;

/**
 * Servlet implementation class EmployeeController
 */
@WebServlet("/employee")
public class AddEmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static EmployeeService employeeService = new EmployeeService();
    /**
     * Default constructor. 
     */
    public AddEmployeeController() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		try {
			System.out.println("In get method.");
			/*
			 * System.out.println("App Name : "+request.getContextPath());
			 * System.out.println("Servelt Name : "+request.getServletPath());
			 */
			int employeeId = Integer.parseInt(request.getParameter("employeeID"));
			String employeeFirstName = request.getParameter("employeeFirstName");
			String employeeMiddleName = request.getParameter("employeeMiddleName");
			String employeeLastName = request.getParameter("employeeLastName");
			long employeeContact = Long.parseLong(request.getParameter("employeeContact"));
			String employeeEmail = request.getParameter("employeeEmail");
			String employeeAddress = request.getParameter("employeeAddress");
			//TODO: Similarly get all the fields data from AddEmployee Page
			//TODO: Create and call respective code for saving data into database
			//i.e. Create packages like beans, services, dao
			//TODO: Call respective methods in hierarchy
			//i.e employeeService.addEmployee(employee).
			
			System.out.println("Employee Id : "+employeeId);
			System.out.println("Employee First Name : "+employeeFirstName);
			System.out.println("Employee Middle Name :"+employeeMiddleName);
			System.out.println("Employee Last Name :"+employeeLastName);
			System.out.println("Employee Contact :"+employeeContact);
			System.out.println("Employee EmailID :"+employeeEmail);
			System.out.println("Employee Address :"+employeeAddress);
			Employee employee = new Employee(employeeId, employeeFirstName, employeeMiddleName, employeeLastName, employeeContact, employeeEmail, employeeAddress);
			employeeService.insert(employee);
			response.sendRedirect("userRegistrationSuccess.html");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Exception : "+e.getMessage());
			e.printStackTrace();
			response.sendRedirect("error.html");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			System.out.println("In post method.");
			/*
			 * System.out.println("App Name : "+request.getContextPath());
			 * System.out.println("Servelt Name : "+request.getServletPath());
			 */
			
			/*
			 * int employeeId = Integer.parseInt(request.getParameter("employeeID")); String
			 * employeeFirstName = request.getParameter("employeeFirstName"); String
			 * employeeMiddleName = request.getParameter("employeeMiddleName"); String
			 * employeeLastName = request.getParameter("employeeLastName"); double
			 * employeeContact =
			 * Double.parseDouble(request.getParameter("employeeContact")); String
			 * employeeEmail = request.getParameter("employeeEmail"); String employeeAddress
			 * = request.getParameter("employeeAddress"); //TODO: Similarly get all the
			 * fields data from AddEmployee Page //TODO: Create and call respective code for
			 * saving data into database //i.e. Create packages like beans, services, dao
			 * //TODO: Call respective methods in hierarchy //i.e
			 * employeeService.addEmployee(employee).
			 * 
			 * System.out.println("Employee Id : "+employeeId);
			 * System.out.println("Employee First Name : "+employeeFirstName);
			 * System.out.println("Employee Middle Name :"+employeeMiddleName);
			 * System.out.println("Employee Last Name :"+employeeLastName);
			 * System.out.println("Employee Contact :"+employeeContact);
			 * System.out.println("Employee EmailID :"+employeeEmail);
			 * System.out.println("Employee Address :"+employeeAddress); Employee employee =
			 * new Employee(employeeId, employeeFirstName, employeeMiddleName,
			 * employeeLastName, employeeContact, employeeEmail, employeeAddress);
			 * employeeService.insert(employee);
			 */
			//request.getRequestDispatcher("userRegistrationSuccess.html").forward(request, response);
			response.sendRedirect("userRegistrationSuccess.html");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Exception : "+e.getMessage());
			e.printStackTrace();
			response.sendRedirect("error.html");
		}
	}

}
