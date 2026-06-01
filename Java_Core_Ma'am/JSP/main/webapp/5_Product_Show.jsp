<%@page import="com.entity.Product"%>
<%@page import="java.util.List"%>
<%@page import="model.Promodel"%>
<%@page import="com.connection.JDBC_Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Product Table</h1>
    <table border="1">
        <thead>
            <tr>
                <th>Product ID</th>
                <th>Product Name</th>
                <th>Product Price</th>
                <th>Product Quantity</th>
                <th>Total Price</th>
            </tr>
        </thead>
        <%
        
Promodel p=new Promodel(JDBC_Connection.getConnection());
List<Product> al=p.allRecord();
for(Product pp:al){
%>
        <tbody>

            <td><%=pp.getId() %></td>
            <td><%=pp.getname() %></td>
            <td><%=pp.getprice() %></td>
            <td><%=pp.getquantity() %></td>
            <td><%=pp.gettotal_price() %></td>
           
            <% 
            
            }
            %>
        </tbody>

        <tfoot></tfoot>
    </table>
</body>
</html>