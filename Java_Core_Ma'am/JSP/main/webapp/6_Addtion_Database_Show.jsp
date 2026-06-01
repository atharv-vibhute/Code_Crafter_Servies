<%@page import="com.entity.Addtion"%>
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
    <table border="1">
        <thead>
            <tr>
                <th>Id</th>
                <th>First Number</th>
                <th>Second Number</th>
                <th>Addition</th>
                <th colspan="2">Status</th>
            </tr>
        </thead>

        <tbody>
        <% 
			Promodel p = new Promodel(JDBC_Connection.getConnection());
        	List<Addtion> ad = p.record();
        	for(Addtion a:ad) {	
        %>
            <tr>
                <td><%= a.getid() %></td>
                <td><%= a.getfirstnumber() %></td>
                <td><%= a.getsecondnumber() %></td>
                <td><%= a.getthirdnumber() %></td>
                <td><button><a href="7_Addtion_Update.jsp?id=<%=a.getid() %>">Update</a></button></td>
                <td><button><a href="delete_addition?id=<%=a.getid() %>">Delete</a></button></td>
            </tr>
            <% } %>
        </tbody>

        <tfoot></tfoot>
    </table>
</body>
</html>