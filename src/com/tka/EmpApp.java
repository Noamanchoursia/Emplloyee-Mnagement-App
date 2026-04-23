package com.tka;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmpApp {
	
	
	public static void main (String [] args) {
		
		System.out.println(" Welcome to employee Management System ");
		System.out.println("----------------------------------------------------");
		
		List<Employee> empList = new ArrayList<>();
		
	    System.out.println(" Entering Employee Data ");
		empList.add( new Employee("naman" , "Dev" , 125000 , 1));
		empList.add( new Employee("Ronit " ,"Dev" , 150000 , 4));
		empList.add( new Employee("Sohan" , "Dev" , 25000 , 2));
		empList.add( new Employee("Mohan" , "Tester" ,5000 , 5));
		empList.add( new Employee("Aman" , "Tester" ,12000 , 3));
		System.out.println(" Employee Data Entered Suceesfully");
		
		System.out.println();
    		 
    	 System.out.println("----------------------------------------------------");
		 System.out.println(" Printing Employee by role Developer");
		 for (Employee emp : empList) {
			 
			  if(emp.getRole().equals("Dev")) {
				  System.out.println(emp);
			  }
		 }
		 
		 System.out.println("----------------------------------------------------");
		 System.out.println(" Printing Employee by role Tester");
		 
		 for (Employee emp : empList) {
			 
			  if(emp.getRole().equals("Tester")){
				  System.out.println(emp);
			  }
		 }
		 
		 System.out.println("----------------------------------------------------");
		 
		 System.out.println(" Printing Employee by role is Developer Profile And salary > 20000");
		 for (Employee emp : empList) {
			 
			  if(emp.getRole() == "Dev" && emp.getSalary()>= 20000) {
				  System.out.println(emp);
			  }
		 }
		 
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("----------------------------------------------------");
		System.out.println(" Sorting The List By Id ");
		Comparator<Employee> empCompById = new EmpIdCompartator();
		Collections.sort(empList ,empCompById  );
		System.out.println(empList);
		
		System.out.println("----------------------------------------------------");
		
		System.out.println(" Sorting The List By Salary ");
		Comparator<Employee> empCompBySalary = new EmpSalaryCompartator();
		Collections.sort(empList ,empCompBySalary);
		System.out.println(empList);
		
        System.out.println("----------------------------------------------------");
		
		System.out.println(" Sorting The List By Salary ");
		Comparator<Employee> empCompByName = new EmpNameCompartator();
		Collections.sort(empList ,empCompByName);
		System.out.println(empList);
		 
	}

}
