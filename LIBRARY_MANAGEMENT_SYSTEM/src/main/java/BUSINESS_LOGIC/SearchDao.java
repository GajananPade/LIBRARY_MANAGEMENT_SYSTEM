package BUSINESS_LOGIC;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchDao {


		public static Connection c=null;
	public 	static ResultSet rs=null;

		
		
	public static ResultSet display(String value) throws ClassNotFoundException 
	{
	    ResultSet rs = null;
	    try {
	    	Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection c = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/Library", "root", "692005");
	        PreparedStatement ps = c.prepareStatement("select * from books where name=?;");
	        
	        
	        ps.setString(1,value );
	        rs = ps.executeQuery();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return rs;
	}
	
}





