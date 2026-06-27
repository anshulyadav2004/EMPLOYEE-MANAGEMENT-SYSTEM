package com.logic;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.controller.Controller;

public class LOGIC {
	private static final int MAX_ATTEMPTs =3;
	 int attempt;
	 
	public void logic() {
		Controller controller = new Controller();
 
	 System.out.println("Welcome to the PORJECT BY Anshul YADAV");
	 
	 
	 int choice =1;
	 
	 while(choice!=0) {
		 
		 System.out.println("Enter the Choice :- \n 1:- INSERT \n 2:- READ \n3:- DELETE \n 4:- UPDATE  \n 5:- Exit");
		 Scanner sc= new Scanner(System.in);
		 try {
			 choice = sc.nextInt();
			 if(choice<0|| choice>5) {
			 
			  attempt++;
			  System.out.print("Kindly Enter the value between 1 & 5. Attempts left:- " + (MAX_ATTEMPTs-attempt));
			  if(attempt>MAX_ATTEMPTs) {
				  System.out.println("Maximum Input limit Reached");
				  choice =0;
				  
			  }
			 
		 }
		 }
		 catch(InputMismatchException e) {
			  e.printStackTrace();
			  System.out.print("Kindly Enter the value between 1 & 5"+(MAX_ATTEMPTs-attempt));
			  attempt++;
			  if(attempt>MAX_ATTEMPTs) {
				  System.out.println("Maximum Input limit Reached");
				  choice =0;
			  }
			  
			 
		 }
		 switch(choice) {
		 case 1:
			  System.out.println("INSERT:-");
			  controller.insert();
			  
			 break;
			 
		 case 2:
			 System.out.println("READ:-");
			 controller.read();
			 break;
		 case 3:
			 System.out.println("DELETE:-");
			 controller.delete();
			 break;
		 case 4:
			 System.out.println("UPDATE:-");
			 controller.update();
			 break;
		 case 5:
			 System.out.println("THANKS FOR USING");
			 choice =0;
			 break;
			 
		 }
		 

}
	}
}