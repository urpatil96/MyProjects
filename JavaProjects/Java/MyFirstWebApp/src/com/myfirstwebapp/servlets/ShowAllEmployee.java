package com.myfirstwebapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.myfirstwebapp.dbconnection.DatabaseConnection;

/**
 * Servlet implementation class ShowAllEmployee
 */
@WebServlet("/ShowAll")
public class ShowAllEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ShowAllEmployee() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String data = request.getParameter("ShowAll");
		out.print("<h1> Employee Details </h1>");
		out.print("<table border=''><tr><th>EmployeeId</th><th>EmployeeFirstName</th><th>EmployeeMiddleName</th><th>EmployeelastName</th>\r\n" + 
				"<th>EmployeeContact</th><th>EmployeeEmail</th><th>EmployeeAddress</th></tr>");
		
		try {
			System.out.println("In Search get method.");
			/*
			 * System.out.println("App Name : "+request.getContextPath());
			 * System.out.println("Servelt Name : "+request.getServletPath());
			 */
			Connection connection = DatabaseConnection.getConnection();
			Statement statement = connection.createStatement();

			String query = "SELECT * FROM Employee";
			System.out.println(query);
			
			// "select * from myDatabase.myTable where name =" + "'" + name + "'"
			ResultSet resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				System.out.println("inside result set");
				out.print("<tr><td>");
				out.print(resultSet.getInt(1));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getString(2));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getString(3));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getString(4));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getInt(5));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getString(6));
				out.print("</td>");
				out.print("<td>");
				out.print(resultSet.getString(7));
				out.print("</td>");
				out.print("</tr>");
				
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Exception : "+e.getMessage());
			e.printStackTrace();
			response.sendRedirect("error.html");
		}
		out.print("</table>");

	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
