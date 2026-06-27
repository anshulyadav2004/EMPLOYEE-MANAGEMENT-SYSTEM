package com.dto;

public class dto {
	private String name;
	private String Address;
	private String dob;
	private char gender;
	private String dept;
	
	public dto() {
		
	}
	public dto(String name , String address , String dob, char gender, String dept ) {
		this.name = name;
		this.Address =address;
		this.dob=dob;
		this.gender= gender;
		this.dept= dept;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	 

}
