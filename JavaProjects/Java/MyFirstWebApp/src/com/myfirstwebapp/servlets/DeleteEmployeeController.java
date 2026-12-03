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
 * Servlet implementation class DeleteEmployeeController
 */
@WebServlet("/DeleteEmployee")
public class DeleteEmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static EmployeeService employeeService = new EmployeeService();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteEmployeeController() {
        //super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		try {
			System.out.println("In Delete Get Method");
			int empid = Integer.parseInt(request.getParameter("employeeID"));
			
			System.out.println("Employee Id : "+empid);
			employeeService.deleteEmployee(empid);
			
		}catch (Exception e) {
			// TODO: handle exception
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
		doGet(request, response);
	}

}
