package com.jstldemo; 

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sun.source.tree.ArrayAccessTree;

@WebServlet("/DemoServlet")
public class DemoServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
//		String name="Nasreen";
//		request.setAttribute("label", name);
//		Student s = new Student(1,"Nazi");
//		request.setAttribute("student", s);
		List<Student> students = Arrays.asList(new Student(1,"Nazi"),new Student(2,"Indu"), new Student(3,"Fayaz"));
		request.setAttribute("students", students);

		RequestDispatcher rd = request.getRequestDispatcher("display.jsp");
		rd.forward(request, response);
	}

}
