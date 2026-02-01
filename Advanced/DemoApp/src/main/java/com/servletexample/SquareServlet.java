package com.servletexample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


//@WebServlet("/sq") //->annotation
public class SquareServlet extends HttpServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException 
	{
		
		PrintWriter out = res.getWriter();
		//	int k = (int) req.getAttribute("Square");
		//	k = k*k;
		
		// for send redirect we have to do implementation here using req object
		//int k = Integer.parseInt(req.getParameter("k")) 

		//session management
		//HttpSession session = req.getSession();
		//int k = (int) session.getAttribute("k");
		
		int k=0;
		//cookie management
	    Cookie[] cookies = req.getCookies();
	    for(Cookie c: cookies) {
	    	if(c.getName().equals("k")) {
	    		k = Integer.parseInt(c.getValue());
	    	}
	    }
	    
		k = k*k;
		out.println("Square of addition of both numbers is: "+k);
		
		out.print("Hi <br> ");
		ServletContext ctx = getServletContext();
		String phn = ctx.getInitParameter("Phone");
		out.println(phn);
		
	}

}
