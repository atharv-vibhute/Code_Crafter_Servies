package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.connection.JDBC_Connection;
import com.entity.Student;

import model.Promodel;

/**
 * Servlet implementation class Register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Register() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		String name =request.getParameter("name");
		String address = request.getParameter("address");
		String password = request.getParameter("password");
		
		System.out.println(name + " " + address + " " + password);
		
		Student s=new Student();
		s.setname(name);
		s.setaddress(address);
		s.setpassword(password);
		
		try {
		Promodel p=new Promodel(JDBC_Connection.getConnection());
		boolean b=p.insert(s);
		if(b) {
			response.sendRedirect("Student_Register.jsp");
		}
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
