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

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class Issuebook extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("uname");
        String bookname = request.getParameter("book");

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Library", "root", "692005");

            // -------------------------
            // 1. Check User Validity
            // -------------------------
            PreparedStatement psUser = con.prepareStatement("SELECT * FROM library WHERE name=?");
            psUser.setString(1, username);
            ResultSet rsUser = psUser.executeQuery();

            if (!rsUser.next()) {
                out.println("Invalid User! User not found.");
                return;
            }

            // -------------------------
            // 2. Check Book Validity
            // -------------------------
            PreparedStatement psBook = con.prepareStatement("SELECT * FROM books WHERE name=?");
            psBook.setString(1, bookname);
            ResultSet rsBook = psBook.executeQuery();

            if (!rsBook.next()) {
                out.println("Invalid Book! Book not found.");
                return;
            }

            String status = rsBook.getString("status");

            // -------------------------
            // 3. Check Availability
            // -------------------------
            if (status.equals("issued")) {
                out.println("Sorry! This book is already issued.");
                return;
            }

            // -------------------------
            // 4. Insert Into issuedbook Table
            // -------------------------
             java.sql.Date issueDate = new java.sql.Date(System.currentTimeMillis());

             // now we add the Logic of returning the book after 10 days
             
             LocalDate TodaysDate=LocalDate.now();// now we got the current date using the LocalDate class
             LocalDate ReturnDate=TodaysDate.plusDays(10);// now we add the todays date plus after 10 days
            // now we need to convert this date into java.sql.Date
           
             
             Date Return=Date.valueOf(ReturnDate);
            PreparedStatement psInsert = con.prepareStatement(
            		"INSERT INTO Issuedbooks values(?,?,?,?,?,?);");
            psInsert.setString(1, username);
            psInsert.setString(2, bookname);
            psInsert.setDate(3, issueDate);// <-- Today’s date stored here
            psInsert.setString(4, "issued");
            psInsert.setDate(5, Return);

psInsert.setInt(6, 0);            
            
            
            

            psInsert.executeUpdate();

            // -------------------------
            // 5. Update Book Status
            // -------------------------
            PreparedStatement psUpdate = con.prepareStatement(
                    "UPDATE books SET status='issued' WHERE name=?");
            psUpdate.setString(1, bookname);
            psUpdate.executeUpdate();

            out.println("Book Issued Successfully!");

        } catch (Exception e) {
            out.println("Error: " + e);
        }
    }
}