package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.connection.JDBC_Connection;
import com.entity.Employee;

import model.Promodel;

/**
 * Servlet implementation class update
 */
@WebServlet("/update")
public class update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update() {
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
		int id=Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String salary = request.getParameter("salary");
		int Sa = Integer.parseInt(salary);
		System.out.println(name + " " + salary);
		
		Employee e = new Employee();
		e.setid(id);
		e.setname(name);
		e.setsalary(Sa);
		
		try {
			Promodel p = new Promodel(JDBC_Connection.getConnection());
			boolean c = p.update(e);
			if(c) {
				response.sendRedirect("Employee_Registration_Show.jsp");
			}
		} catch(Exception k) {
			k.printStackTrace();
		}
	}

}
