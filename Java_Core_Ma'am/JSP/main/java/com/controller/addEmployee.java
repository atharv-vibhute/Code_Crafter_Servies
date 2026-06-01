package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.connection.JDBC_Connection;
import com.entity.EmployeeMCA;

import model.Promodel;

/**
 * Servlet implementation class addEmployee
 */
@WebServlet("/addEmployee")
public class addEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addEmployee() {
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
		
		String name = request.getParameter("name");
		int salary = Integer.parseInt(request.getParameter("salary"));
		
		System.out.println(name + " " + salary);
		
		EmployeeMCA obj = new EmployeeMCA();
		obj.setName(name);
		obj.setSalary(salary);
		
		
		try {
			Promodel p = new Promodel(JDBC_Connection.getConnection());	
			boolean b = p.insertEmployee(obj);
			if(b) {
				response.sendRedirect("8_Employee_Registraction_Show.jsp");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
