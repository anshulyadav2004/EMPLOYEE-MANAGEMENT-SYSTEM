package com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.dto.dto;

public class dao {
	public dao()   {
		
		try {
			createtable();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void createtable() throws Exception {
		Connection con = ConnectionFactory.getConnection();
		 
		String sql = "CREATE TABLE IF NOT EXISTS employee ("
	            + "name VARCHAR(100), "        
	            + "address VARCHAR(200), "    
	            + "dob VARCHAR(50), "                 
	            + "gender CHAR(1), "           
	            + "dept VARCHAR(50))";
		 
		 
		 Statement stmt = con.createStatement();
		 stmt.executeUpdate(sql);
		 
		 System.out.println("TABLE CREATED");
		  ConnectionFactory.close(stmt);
		  ConnectionFactory.close(stmt);
		  
		 
	}
	
	public void insert(dto dto) throws SQLException {
		Connection con = null;
		Statement stmt = null;
		
		String sql = "INSERT INTO employee (name, address, dob, gender, dept) " 
		           + "VALUES ('" + dto.getName() + "', '" 
		           + dto.getAddress() + "', '" 
		           + dto.getDob() + "', '" 
		           + dto.getGender() + "', '" 
		           + dto.getDept() + "')";
		
		con = ConnectionFactory.getConnection();
		
		stmt = con.createStatement(); 
		stmt.execute(sql);
		System.out.print("Insert successful");
	}
	public void read(String name) throws Exception {
		Connection con = null;
		Statement stmt = null;
		ResultSet result = null;
		
		 
		 
		String sql = "SELECT * FROM employee WHERE name = '" + name + "'";
		con = ConnectionFactory.getConnection();
		stmt = con.createStatement();
		result = stmt.executeQuery(sql);
		
		if(result.next()) {
			 
			String name1 = result.getString("name");
			String address = result.getString("address");
			String dob = result.getString("dob");
			String genderStr = result.getString("gender");  
			String dept = result.getString("dept");

			 
			char gender = (genderStr != null && !genderStr.isEmpty()) ? genderStr.charAt(0) : 'U';

			 
			System.out.println("\n================ EMPLOYEE DETAILS ================");
			System.out.println("Name       : " + name1);
			System.out.println("Address    : " + address);
			System.out.println("D.O.B      : " + dob);
			System.out.println("Gender     : " + gender);
			System.out.println("Department : " + dept);
			System.out.println("==================================================");
			
		}else {
			System.out.print("User Not Found");
		}
		ConnectionFactory.close(result ); 
		   ConnectionFactory.close(stmt); 
		   ConnectionFactory.close(con ); 
		
	}
	public void delete(String name) throws Exception {
		Connection con=null;
		Statement stmt=null;
		
		con = ConnectionFactory.getConnection();
		 
		String sql = "DELETE FROM employee WHERE name = '" +name + "'";
		   stmt=con.createStatement();
		
		int executeUpdate =stmt.executeUpdate(sql);
		
		if (executeUpdate > 0) { 
		    System.out.println("DATA DELETED"); 
		   } else { 
		    System.out.println("USER NOT FOUND"); 
		   } 
		ConnectionFactory.close(stmt); 
		   ConnectionFactory.close(con );
		
		
	}
	public void update(String address,String name) throws Exception {
		
		Connection connection = null; 
		  Statement statement = null; 
		 
		  try { 
		 
		 
			  String sql = "UPDATE employee SET address = '" + address+ "' WHERE name = '" + name + "'";
		   connection = 
		ConnectionFactory.getConnection(); 
		   statement = connection.createStatement(); 
		   int executeUpdate = 
		statement.executeUpdate(sql); // NO DATA 
		   if (executeUpdate > 0) { 
		    System.out.println("DATA UPDATED"); 
		   } else { 
		    System.out.println("USER NOT FOUND"); 
		   } 
		 
		  } catch (SQLException e) { 
		   e.printStackTrace(); 
		  } finally { 
		   ConnectionFactory.close(statement); 
		   ConnectionFactory.close(connection); 
		  } 
		 
		 } 
		
	 

}
