package com.EmployeeServelet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection{
	public static Connection getConnection(){
	try {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/EmployeeServelet","root","Deekshitha@414");
		System.out.println("connection");
		return con;
	}
	catch(SQLException e){
		e.printStackTrace();
	}
	return null;
	}
}
//public class DBConnection {
//	private static String url="jdbc:mysql://localhost:3306/EmployeeServelet";
//	private static String username="root";
//	private static String password="Deekshitha@414";
//	public static Connection getConnection() {
//		try {
//           return(DriverManager.getConnection(url,username,password));
//		}
//		catch(SQLException e) {
//			e.printStackTrace();
//		}
//		return null;
//	}
//}
