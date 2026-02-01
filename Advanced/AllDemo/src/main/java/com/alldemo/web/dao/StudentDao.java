package com.alldemo.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.alldemo.web.model.Student;

public class StudentDao {
	Connection conn;
	String url = "jdbc:mysql://localhost:3306/demo";
    String user = "root";
    String pass = "root";
	
	public Student getStudent(int id) {
		Student s = new Student();
		try {
			 Class.forName("com.mysql.jdbc.Driver");
			 conn = DriverManager.getConnection(url,user,pass);
			 String query = "select * from student where id=?";
			 PreparedStatement st = conn.prepareStatement(query);
			 st.setInt(1,id);
			 ResultSet rs = st.executeQuery();
			 while(rs.next()) {
				s.setId(rs.getInt(1));
				s.setName(rs.getString(2));
			 }
		}
		catch(Exception e ) {
			e.printStackTrace();
		}
		return s;
		
	}

	
}
