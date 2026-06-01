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
 * Servlet implementation class Product_Registration
 */
@WebServlet("/Product_Registration")
public class Product_Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Product_Registration() {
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
		String price = request.getParameter("price");
		String quantity = request.getParameter("quantity");
		String total_price = request.getParameter("total_price");
		
		float pprice = Float.parseFloat(price);
		float pquantity = Float.parseFloat(quantity);
		float ptotal_price = Float.parseFloat(total_price);
		
		System.out.println(name + " " + pprice + " " + pquantity + " " + ptotal_price);
		
		Product pr = new Product();
		pr.setname(name);
		pr.setprice(pprice);
		pr.setquantity(pquantity);
		pr.settotal_price(ptotal_price);		
		
		try {
			Promodel p = new Promodel(JDBC_Connection.getConnection());
			boolean b = p.insert(pr);
			if(b) {
				response.sendRedirect("4_Product_Addtion.jsp");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
