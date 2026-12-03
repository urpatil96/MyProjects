package com.java.sms.dbconnection;

import java.io.ObjectInputStream.GetField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author umpatil
 * This is the connection class of student management system.
 */
public class DatabaseConnection {
	public static Connection connection;
	private DatabaseConnection() {
		
	}
	
	public static Connection getConnection() throws ClassNotFoundException, SQLException{
			
		if(connection==null) {
			//Load the database driver with forClass method.
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			//Create the Connection
			connection =  DriverManager.getConnection("jdbc:oracle:thin:@10.97.106.62:1521:orcl", "Test1", "test1");
			
		}
		return connection;

		
	}
	

}
	