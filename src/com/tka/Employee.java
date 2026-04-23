package com.tka;

public class Employee {
   
	String name ;
	String role;
	int salary;
	int emp_id;
	
	Employee(){
		
	}
    Employee( String name , String role , int salary ,int emp_id){
	    this.name = name;
	    this.role = role;
	    this.salary = salary;
	    this.emp_id = emp_id;
	    
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", role=" + role + ", salary=" + salary + ", emp_id=" + emp_id + "]";
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
    
    
	
	
	
}
