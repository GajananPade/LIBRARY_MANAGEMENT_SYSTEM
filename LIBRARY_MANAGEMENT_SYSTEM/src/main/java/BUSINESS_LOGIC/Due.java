package BUSINESS_LOGIC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Due {

	public static Connection c=null;
	public static ResultSet rs=null;
	
	
	
	public static ResultSet Check(String uname,String Book) throws SQLException
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		c=	DriverManager.getConnection("jdbc:mysql://localhost:3306/Library","root","692005");
	
PreparedStatement ps=		c.prepareStatement("select * from Issuedbooks where bookname=?;");
	ps.setString(1, Book);
rs=	ps.executeQuery();

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return rs;
		
	}
	
}
