package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	
	 private static final String URL="jdbc:mysql://localhost:3306/pro";
	 private static final String username="root";
	 private static final String password ="";
	 
	 public static Connection getConnection() {
		 Connection con=null;
		  
		 try {
			  con = DriverManager.getConnection(URL,username,password);
			
		 } catch (SQLException e) {
			 
			e.printStackTrace();
		 }
		 
		 return con;
		 
		 
		 
	 }
	 public static void close(AutoCloseable resource) throws Exception {
		 if(resource!=null) {
			 
			 resource.close();
		 }
		 
		 
	 }
	 
	 
	 
}
