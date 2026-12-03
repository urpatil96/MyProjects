package com.ems.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

	public static Connection connection;

	private DatabaseConnection() {
		// Register load driver
	}

	public static Connection getConnection() {
		try {
			if (connection == null) {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				// Create Connection
				connection = DriverManager.getConnection("jdbc:oracle:thin:@tibqadb-scan:1521/TIBQADB", "admin670", "Tibco321");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block

		}
		return connection;
	}

}
