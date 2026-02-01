package com.servletexample;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//@WebServlet("/add") //->annotation
public class AddServlet extends HttpServlet {

	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException 
	{
		int i = Integer.parseInt(req.getParameter("num1"));
		int j= Integer.parseInt(req.getParameter("num2"));
		int k = i + j;
		System.out.println(k);
		res.getWriter().println("Result is :"+k);
		//req dispacther -> we are dispacthing request from one servlet to another one
		//RequestDispatcher rd = req.getRequestDispatcher("sq");
		//req.setAttribute("Square",k);
	    //rd.forward(req, res);
		
	    // using send direct 
	    //   res.sendRedirect("sq?k="+k);  -> called as URLrewriting
	    
		//session management 
	    //HttpSession session = req.getSession();
	    //session.setAttribute("k", k);
		
		//cookie management
		Cookie cookie = new Cookie("k",k+"");
		res.addCookie(cookie);
		res.sendRedirect("sq");
		
	}
	
	
	// if you mention as post method in html method type the below method
	// will be called
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException 
	{
		int i = Integer.parseInt(req.getParameter("num1"));
		int j= Integer.parseInt(req.getParameter("num2"));
		int k = i + j;
		System.out.println(k);
		res.getWriter().println("Result is :"+k);
	}
	
}
