package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.connection.JDBC_Connection;
import com.entity.Addtion;

import model.Promodel;

/**
 * Servlet implementation class update_addition
 */
@WebServlet("/update_addition")
public class update_addition extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update_addition() {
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
		
		int id = Integer.parseInt(request.getParameter("aid"));
		int fn = Integer.parseInt(request.getParameter("afn"));
		int sn = Integer.parseInt(request.getParameter("asn"));
		int rn = fn + sn;
		
		System.out.println(id + " " + fn + " " + sn + " " + rn);
		
		Addtion a = new Addtion();
		a.setid(id);
		a.setfirstnumber(fn);
		a.setsecondnumber(sn);
		a.setthirdnumber(rn);
		
		try {
			Promodel p = new Promodel(JDBC_Connection.getConnection());
			boolean b = p.updatea(a);
			if(b) {
				response.sendRedirect("6_Addtion_Database_Show.jsp");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
