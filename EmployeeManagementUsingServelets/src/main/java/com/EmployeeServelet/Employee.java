package com.EmployeeServelet;

public class Employee {
       int id;
       String name;
       String email;
       String depart;
       long phone;
	   public Employee(int id, String name, String email, String depart, long phone) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.depart = depart;
		this.phone = phone;
	   }
	   public int getId() {
		   return id;
	   }
	   public void setId(int id) {
		   this.id = id;
	   }
	   public String getName() {
		   return name;
	   }
	   public void setName(String name) {
		   this.name = name;
	   }
	   public String getEmail() {
		   return email;
	   }
	   public void setEmail(String email) {
		   this.email = email;
	   }
	   public String getDepart() {
		   return depart;
	   }
	   public void setDepart(String depart) {
		   this.depart = depart;
	   }
	   public long getPhone() {
		   return phone;
	   }
	   public void setPhone(long phone) {
		   this.phone = phone;
	   }
	   
       
}
