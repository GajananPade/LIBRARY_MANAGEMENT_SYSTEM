package BUSINESS_LOGIC;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class Logout extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		HttpSession s=request.getSession(false);
		String name=(String) s.getAttribute("uname");
				String status=(String) s.getAttribute("status");
		
		out.println("uname="+name);
		out.println("status="+status);
		
		if(name!=null && status !=null)
		{
			s.invalidate();
			out.println("<script>alert('You have been logged out Successfully'); window.location='index.jsp';</script>");

			
			
		}
		else
		{
			out.println("<script>alert(' FIRST YOU LOGIN THE LIBRARY MANAGEMENT SYSTEM APPLICATION'); </script>");

		}
	}

}
