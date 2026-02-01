package com.alldemo.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alldemo.web.dao.StudentDao;
import com.alldemo.web.model.Student;

/**
 * Servlet implementation class GetStudentController
 */
@WebServlet("/getStudent")
public class GetStudentController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("sid"));
		StudentDao dao = new StudentDao();
		Student s1 = dao.getStudent(id);
		request.setAttribute("Student", s1);
		RequestDispatcher rd = request.getRequestDispatcher("showStudent.jsp");
		rd.forward(request, response);
		//cant use response.sendRedirect("showStudent.jsp") as it will create a new request and send it 
    	// to use sendredirect set attribute in Httpsession session = request.getSession() and set attribute here
		
		
		
	}
	
}
