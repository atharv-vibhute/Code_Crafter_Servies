package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.connection.JDBC_Connection;
import com.entity.*;

import model.Promodel;

/**
 * Servlet implementation class Addition_Servlet
 */
@WebServlet("/Addition_Servlet")
public class Addition_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Addition_Servlet() {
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
		
		String first_number = request.getParameter("first_number");
		String second_number = request.getParameter("second_number");
		int fn = Integer.parseInt(first_number);
		int sn = Integer.parseInt(second_number);
		int tn = fn + sn;
		
		System.out.println("First number: " + fn + "Second number: " + sn + "Addtion: " + tn);
		
		Addtion a = new Addtion();
		a.setfirstnumber(fn);
		a.setsecondnumber(sn);
		a.setthirdnumber(tn);
		
		try {
			Promodel p = new Promodel(JDBC_Connection.getConnection());
			boolean b = p.insert(a);
			if(b) {
				response.sendRedirect("3_Addtion_Database.jsp");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
