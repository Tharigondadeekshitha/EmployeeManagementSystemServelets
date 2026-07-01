package com.EmployeeServelet;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeDAO {
	public static boolean addEmployee(String id,String name,String email,String depart,String phone) {
		String query="insert into Employee_Details values(?,?,?,?,?)";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(query)){
			System.out.println("connection");
			ps.setString(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setString(4, depart);
			ps.setString(5, phone);
			int i=ps.executeUpdate();
			if(i==0) 
				return false;
			else
				return true;
		}
		catch(SQLException e){
			e.printStackTrace();
			return false;
		}
    }  
    public static boolean deleteEmployee(String id) {
    String query="delete from Employee_Details where id=?";
   	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	}catch(ClassNotFoundException e) {
		e.printStackTrace();
	}
	try(Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(query)){
		System.out.println("connection");
		ps.setString(1, id);
		int i=ps.executeUpdate();
		if(i>0) 
			return true;
		else
			return false;
	}
	catch(SQLException e){
		e.printStackTrace();
		return false;
	}
    }
}
