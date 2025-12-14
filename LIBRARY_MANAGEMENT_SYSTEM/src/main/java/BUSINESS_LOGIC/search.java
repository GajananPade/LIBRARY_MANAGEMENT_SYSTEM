package BUSINESS_LOGIC;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class search extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
response.setContentType("text/html");
PrintWriter out=response.getWriter();

String value=request.getParameter("search");

try {
	ResultSet rs=SearchDao.display(value);
	
	if(rs.next())
	{
		out.println("BOOK DETAILS");
		out.println("<br>");
		out.println("Book Id="+rs.getString(1));
		out.println("<br>");

		out.println("Book Name="+rs.getString(2));
		out.println("<br>");

		out.println("Book Author="+rs.getString(3));
		out.println("<br>");

		out.println("Book Price ="+rs.getString(4));
		out.println("<br>");

		out.println("Book Edition="+rs.getString(5));
		out.println("<br>");

		out.println("Book Status="+rs.getString(6));

		
	}
	
	else
	{
		 out.println("Sorry this book not present in our library");
	}
} catch (ClassNotFoundException | SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	
	}

}
