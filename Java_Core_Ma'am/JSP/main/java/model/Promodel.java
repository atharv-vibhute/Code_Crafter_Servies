package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.controller.Addition_Servlet;
// import com.entity.Student;
import com.entity.*;

public class Promodel {
	
	Connection con;
	
	public Promodel(Connection con) {
		super();
		this.con=con;
	}

	public boolean insert(Student s) throws SQLException {
		boolean b=false;
		String sql="insert into student(sname,saddress,spassword) values(?,?,?)";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setString(1, s.getname());
		ps.setString(2, s.getaddress());
		ps.setString(3, s.getpassword());
		int i=ps.executeUpdate();
		if(i==1) {
			b=true;
			System.out.println("Record Insert");
		}
		
		return b;
	}
	
	
	public boolean insert(Employee e) throws SQLException {
		boolean c = false;
		String sql2 = "insert into employee(ename, esalary) values(?,?)";
		PreparedStatement ps2 = con.prepareStatement(sql2);
		ps2.setString(1, e.getname());
		ps2.setInt(2, e.getsalary());
		int j = ps2.executeUpdate();
		if(j == 1) {
			c = true;
			System.out.println("Record Insert");
		}
		
		return c;
	}
	
	// Addition of employee in database -
	public boolean insertEmployee(EmployeeMCA obj) throws SQLException {
		boolean d = false;
		String sql14 = "insert into employee_mca(name, salary) values(?, ?)";
		PreparedStatement ps14 = con.prepareStatement(sql14);
		ps14.setString(1, obj.getName());
		ps14.setInt(2, obj.getSalary());
		int f = ps14.executeUpdate();
		if(f == 1) {
			d = true;
			System.out.println("New employee added");
		}
		
		return d;
	}
	
	public List<Employee> arecord() throws SQLException {
		ArrayList<Employee> ae = new ArrayList<>();
		Employee object = null;
		
		String sql6 = "select * from employee";
		PreparedStatement ps6 = con.prepareStatement(sql6);
		ResultSet rs5 = ps6.executeQuery();
		while(rs5.next()) {
			object = new Employee();
			object.setid(rs5.getInt(1));
			object.setname(rs5.getString(2));
			object.setsalary(rs5.getInt(3));
			ae.add(object);
		}
		return ae;
	}
	
	
	public boolean insert(Addtion a) throws SQLException {
		boolean d = false;
		String sql3 = "insert into addition(afn, asn, arn) values(?,?,?)";
		PreparedStatement ps3 = con.prepareStatement(sql3);
		ps3.setInt(1, a.getfirstnumber());
		ps3.setInt(2, a.getsecondnumber());
		ps3.setInt(3, a.getthirdnumber());
		int k = ps3.executeUpdate();
		if(k == 1) {
			d = true;
			System.out.println("Record Insert");
		}
		
		return d;
	}
	
	public List<Addtion> record() throws SQLException {
		ArrayList<Addtion> ad = new ArrayList<Addtion>();
		Addtion a = null;
		String sql5 = "select * from addition";
		PreparedStatement ps5 = con.prepareStatement(sql5);
		ResultSet rs5 = ps5.executeQuery();
		while(rs5.next()) {
			a = new Addtion();
			a.setid(rs5.getInt(1));
			a.setfirstnumber(rs5.getInt(2));
			a.setsecondnumber(rs5.getInt(3));
			a.setthirdnumber(rs5.getInt(4));
			ad.add(a);
		}
		
		return ad;
	}
	
	// Show the Employee - 
	public List<EmployeeMCA> show() throws SQLException {
		ArrayList<EmployeeMCA> all = new ArrayList<>();
		EmployeeMCA obj = null;
		String sql13 = "Select * from employee_mca";
		PreparedStatement ps13 = con.prepareStatement(sql13);
		ResultSet rs13 = ps13.executeQuery();
		while(rs13.next()) {
			obj = new EmployeeMCA();
			obj.setId(rs13.getInt(1));
			obj.setName(rs13.getString(2));
			obj.setSalary(rs13.getInt(3));
			all.add(obj);
		}
		return all;
	}
	
	
	public boolean insert(Product pr) throws SQLException {
		boolean f = false;
		String sql4 = "insert into product_registration(name, price, quantity, total_price) values(?, ?, ?, ?)";
		PreparedStatement ps4 = con.prepareStatement(sql4);
		ps4.setString(1, pr.getname());
		ps4.setFloat(2, pr.getprice());
		ps4.setFloat(3, pr.getquantity());
		ps4.setFloat(4, pr.gettotal_price());
		int l = ps4.executeUpdate();
		if(l == 1) {
			f = true;
			System.out.println("Record Insert");
		}
		
		return f;
	}
	
public	List<Product> allRecord() throws SQLException{
	
	ArrayList<Product> al=new ArrayList<Product>();
	Product pp=null;
	String sql="select * from product_registration";
	PreparedStatement ps=con.prepareStatement(sql);
	ResultSet rs=ps.executeQuery();
	while(rs.next()) {
		pp=new Product();
		pp.setId(rs.getInt(1));
		pp.setname(rs.getString(2));
		pp.setprice(rs.getFloat(3));
		pp.setquantity(rs.getFloat(4));
		pp.settotal_price(rs.getFloat(5));
		al.add(pp);
		
	}
	return al;
		
	}

public boolean delete(int id) throws SQLException {
		
	boolean b=false;
	String sql="delete from employee where eid = ?";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setInt(1, id);
	int i=ps.executeUpdate();
	if(i==1) {
		System.out.println("Delete record");
		b=true;
	}
	
	return b;
}

public boolean deletea(int id) throws SQLException {
	boolean c = false;
	String sql9 = "delete from addition where aid = ?";
	PreparedStatement ps9 = con.prepareStatement(sql9);
	ps9.setInt(1, id);
	int j = ps9.executeUpdate();
	if(j == 1) {
		System.out.println("Delete Record");
		c = true;
	}
	return c;
}

// Delete Employee from the database -
public boolean deleteEmployee(int id) throws SQLException {
	boolean g = false;
	String sql15 = "delete from employee_mca where id = ?";
	PreparedStatement ps15 = con.prepareStatement(sql15);
	ps15.setInt(1, id);
	int h = ps15.executeUpdate();
	if(h == 1) {
		System.out.println("Old Employee deleted");
		g = true;
	}
	return g;
}

public	List<Employee> checkid(int id) throws SQLException{
	
	ArrayList<Employee> al=new ArrayList<Employee>();
	Employee pp=null;
	String sql="select * from employee where eid=?";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setInt(1, id);
	ResultSet rs=ps.executeQuery();
	while(rs.next()) {
		pp=new Employee();
		pp.setid(rs.getInt(1));
		pp.setname(rs.getString(2));
		pp.setsalary(rs.getInt(3));
		
		
		al.add(pp);
		
	}
	return al;
		
	}

public List<Addtion> checkkida(int id) throws SQLException {
	ArrayList<Addtion> ol = new ArrayList<>();
	Addtion aa = null;
	String sql10 = "Select * from addition where aid = ?";
	PreparedStatement ps10 = con.prepareStatement(sql10);
	ps10.setInt(1, id);
	ResultSet rs10 = ps10.executeQuery();
	while(rs10.next()) {
		aa = new Addtion();
		aa.setid(rs10.getInt(1));
		aa.setfirstnumber(rs10.getInt(2));
		aa.setsecondnumber(rs10.getInt(3));
		aa.setthirdnumber(rs10.getInt(4));
		
		ol.add(aa);
	}
	return ol;
}

public List<EmployeeMCA> checkEmployeeId(int id) throws SQLException {
	ArrayList<EmployeeMCA> alll = new ArrayList<>();
	EmployeeMCA ob = null;
	String sql16 = "Select * from employee_mca where id = ?";
	PreparedStatement ps16 = con.prepareStatement(sql16);
	ps16.setInt(1, id);
	ResultSet rs16 = ps16.executeQuery();
	while(rs16.next()) {
		ob = new EmployeeMCA();
		ob.setId(rs16.getInt(1));
		ob.setName(rs16.getString(2));
		ob.setSalary(rs16.getInt(3));
		
		alll.add(ob);
	}
	return alll;
}

public boolean update(Employee e) throws SQLException {
	boolean c = false;
	String sql2 = "update employee set ename=?, esalary=? where eid=?";
	PreparedStatement ps2 = con.prepareStatement(sql2);
	
	ps2.setString(1, e.getname());
	ps2.setInt(2, e.getsalary());
	ps2.setInt(3, e.getid());
	int j = ps2.executeUpdate();
	if(j == 1) {
		c = true;
		System.out.println("Record Update");
	}
	
	return c;
}

public boolean updatea(Addtion a) throws SQLException {
	boolean d = false;
	String sql13 = "update addition set afn=?, asn=?, arn=? where aid=?";
	PreparedStatement ps13 = con.prepareStatement(sql13);
	ps13.setInt(1, a.getfirstnumber());
	ps13.setInt(2, a.getsecondnumber());
	ps13.setInt(3, a.getthirdnumber());
	ps13.setInt(4, a.getid());
	
	int k = ps13.executeUpdate();
	
	if(k == 1) {
		d = true;
		System.out.println("Record Update");
	}
	
	return d;
}

public boolean updateEmployee(EmployeeMCA o) throws SQLException {
	boolean v = false;
	String sql17 = "update employee_mca set name=?, salary=? where id=?";
	PreparedStatement ps17 = con.prepareStatement(sql17);
	
	ps17.setString(1, o.getName());
	ps17.setInt(2, o.getSalary());
	ps17.setInt(3, o.getId());
	
	int num = ps17.executeUpdate();
	
	if(num == 1) {
		v = true;
		System.out.println("Updated Employee details");
	}
	
	return v;
}

}
