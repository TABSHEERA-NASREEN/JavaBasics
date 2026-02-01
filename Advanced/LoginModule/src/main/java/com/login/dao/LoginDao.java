package com.login.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDao {
	Connection conn;
	String url = "jdbc:mysql://localhost:3306/demo1";
    String user = "root";
    String pass = "root";
   
   

	public boolean checkCredentials(String uname, String password) {
		
		try {
			 Class.forName("com.mysql.jdbc.Driver");
			 conn = DriverManager.getConnection(url,user,password);
			 String query = "select * from login where username=? and password=?";
			 PreparedStatement st = conn.prepareStatement(query);
			 st.setString(1,uname);
			 st.setString(2, password);
			 ResultSet rs = st.executeQuery();
			 while(rs.next()) {
				 return true;
			 }
		}
		catch(Exception e ) {
			e.printStackTrace();
		}
			return false;
		
	}
	
}
