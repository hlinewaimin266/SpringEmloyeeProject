package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	
public static void main (String[] args) throws SQLException, ClassNotFoundException {
	System.out.println( myConnection() + " Connection sucessfull");
	
	
}
	public static Connection myConnection() throws SQLException {
			try {
	            Class.forName("com.mysql.cj.jdbc.Driver");}
	         catch (ClassNotFoundException e) {
	            throw new SQLException("MySQL Driver not found!", e);
	        }

	        String url = "jdbc:mysql://localhost:3306/employeedb";
	        String username = "root";
	        String password = "259574";

	        Connection con = DriverManager.getConnection(url, username, password);

	        System.out.println("Database connection successful!");

	        return con;
	    }}