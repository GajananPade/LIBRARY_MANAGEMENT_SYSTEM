package BUSINESS_LOGIC;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class Registation extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session =request.getSession();
		session.setAttribute("status", "REGISTRATION");
		
response.setContentType("text/html");
PrintWriter out=response.getWriter();

String uname=request.getParameter("uname");
String password=request.getParameter("password");
String email=request.getParameter("email");
String address=request.getParameter("add");





try
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/Library","root","692005");
	PreparedStatement ps=c.prepareStatement("select * from library where password=? and name=?;");
ps.setString(1, password);
ps.setString(2, uname);

ResultSet rs=ps.executeQuery();

if(rs.next())
{  
	HttpSession session1=request.getSession();
	session1.setAttribute("uname", uname);
	RequestDispatcher rd=request.getRequestDispatcher("exists.jsp");
rd.forward(request, response);
}
else
{
	
	PreparedStatement x=InsertDao.display(password,uname,email,address);
int x1=x.executeUpdate();
if(x1>0)
{
	RequestDispatcher rd=request.getRequestDispatcher("/success.jsp");
	rd.forward(request, response);
}
else
{
	RequestDispatcher rd=request.getRequestDispatcher("/failure.jsp");
	rd.forward(request, response);
}
}}
catch(Exception e)
{
	System.out.println(e);
}
	}}
