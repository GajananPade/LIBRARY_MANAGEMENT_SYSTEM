package BUSINESS_LOGIC;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class returnBook extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	response.setContentType("text/html");
	PrintWriter out=response.getWriter();
	

	String uname=request.getParameter("uname");
	String BookName=request.getParameter("book");

	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/Library","root","692005");
	// first we check the user is exists of not
	
PreparedStatement 	ps=c.prepareStatement("select * from Library where name=?;");
	ps.setString(1, uname);
	
	 ResultSet rs=ps.executeQuery();
	if(!rs.next())
	{
		out.println("SORRY THIS USER IS NOT PRESENT IN OUR LIBRARY!");
		return;
	}
	

	
	// check the book exists of our table with Issued State
	

	PreparedStatement ps1=c.prepareStatement("select * from books where name=?;");
	ps1.setString(1, BookName);
	ResultSet rs1=ps1.executeQuery();

	String status1=null;
	if(rs1.next())
	{
	 status1=rs1.getString("status");
	}
	else
	{
		out.println("SORRY THIS BOOK NOT EXIESTS IN OUR LIBRARY!");
	}
	
	
	if ("issued".equals(status1)) {
	    // safe comparison of book return
		
		
		// Business Logic of checking the Due of Book Return Time
		
	PreparedStatement pp=	c.prepareStatement("select * from IssuedBooks where username=?;");
		pp.setString(1, uname);
		
		ResultSet rr=pp.executeQuery();
		Date Issue=null;
		if(rr.next())
		{
		 Issue=rr.getDate("Book_Issued_Date");// we got the IssuedBook Date
		}	
		// now got the book Return Date that means todays date
		
		Date returnd=new Date(System.currentTimeMillis());// todays date
		
		// now we create the Logic of difference between Isssued book and return book date
		// it return the difference in long type
		long diff=ChronoUnit.DAYS.between(Issue.toLocalDate(),returnd.toLocalDate());
		
		// we convert those difference into Interger format
		int diff1=(int)diff;
		
		if(diff1>10)// adding condition if book return time is greter than 10 days then add some Due
		{

			int due=(diff1*50);// if the Due is greter than 7 days then per day 50 rupies due added

			// update the due column with extra days due
			PreparedStatement update =c.prepareStatement("update IssuedBooks set Book_Due =? where bookname=?;");
update.setInt(1, due);// set the due
		 
		update.setString(2, BookName);
		update.executeUpdate();
		
		
		// adding todays Date as a Return Date
		
		 PreparedStatement update1 =c.prepareStatement("update IssuedBooks set user_Book_Return_Date =? where bookname=?;");
			update1.setDate(1, returnd);
			update1.setString(2, BookName);
			update1.executeUpdate();
			
		
	}
		else
		{
			
			
				 PreparedStatement update1 =c.prepareStatement("update IssuedBooks set user_Book_Return_Date =? where bookname=?;");
					update1.setDate(1, returnd);
					update1.setString(2, BookName);
					update1.executeUpdate();
					
				
				
		}
		
		
	PreparedStatement ps3=	c.prepareStatement("update books set status=? where name=?; ");
ps3.setString(1, "Avelabel");
ps3.setString(2, BookName);
ps3.executeUpdate();


PreparedStatement ps4=	c.prepareStatement("update IssuedBooks set status=? where bookname=?; ");
ps4.setString(1,"Book Return");
ps4.setString(2,BookName );
ps4.executeUpdate();


out.println("BOOK RETURN SUCCESSFULLY........!");
	}
	
	else
	{
		out.println("SORRY YOU NOT ISSUE ANY BOOK OF OUR LIBRARY");
	}
	
	
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	}

}
