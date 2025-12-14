package BUSINESS_LOGIC;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;

	public class LoginDao {


			public static Connection c=null;
		public 	static ResultSet rs=null;

			
			
		public static ResultSet display(String uname , String password) throws ClassNotFoundException 
		{
		    ResultSet rs = null;
		    try {
		    	Class.forName("com.mysql.cj.jdbc.Driver");
		        Connection c = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/Library", "root", "692005");
		        PreparedStatement ps = c.prepareStatement("select * from library where name =?and password=?");
		        ps.setString(1, uname);
		        ps.setString(2, password);
		        rs = ps.executeQuery();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return rs;
		}
		
	}

	
	
	

