package BUSINESS_LOGIC;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class CheckDue extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

	response.setContentType("text/html");
	
PrintWriter out=response.getWriter();

String uname=request.getParameter("uname");
String Book=request.getParameter("Book");


try {
	ResultSet rs=Due.Check(uname,Book);
	
	if(rs.next())
	{
		
		int Due=rs.getInt("Book_Due");
		
		//out.println(Due);
		if(Due>0)
		{
			out.println("<h1>YOUR DUE IS ="+Due+"</h1>");
			return;
		}
		if(Due==0)
		{
			out.println("Sorry You Not have any Due");
		}
		
	}	
	else
	{
		out.println("<h1>SORRY YOU NOT ISSUE THIS BOOK...</h1>");
	}
}
 catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}


	

}}
