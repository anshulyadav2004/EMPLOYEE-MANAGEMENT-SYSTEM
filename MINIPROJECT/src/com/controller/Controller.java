package com.controller;

import java.sql.SQLException;
import java.util.Scanner;

import com.dto.dto;
import com.dao.dao;

public class Controller {
	Scanner sc = new Scanner(System.in);
	dao dao = new dao();
	
	public void insert() {
		System.out.println("ENTER THE EMPLOYEE DEPARTMENT");
		 String dept = sc.nextLine();
		System.out.println("ENTER THE EMPLOYEE NAME");
		String name = sc.next();
		System.out.println("ENTER THE EMPLOYEE GENDER");
		char gender = sc.next().charAt(0);
		System.out.println("ENTER THE EMPLOYEE ADDRESS");
		sc.nextLine();
		String add = sc.nextLine();
		System.out.println("ENTER THE EMPLOYEE DOB");
		String dob = sc.next();
		dto dto = new dto(name,add,dob,gender,dept) ;
		
		try {
			dao.insert(dto);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void read() {
		System.out.println("Enter Employee Name");
		 String name = sc.next();
		 sc.nextLine();
		 try {
			dao.read(name);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		
	}
	public void delete() {
		System.out.println("Enter Employee name to Delete");
		 String name = sc.next();
		 try {
			dao.delete(name);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	public void update() {
		System.out.println("Enter Employee address and name  You wants to Update");
		String address =sc.next();
		String name = sc.next();
		try {
			dao.update(address, name);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
            
	}
	 

}
