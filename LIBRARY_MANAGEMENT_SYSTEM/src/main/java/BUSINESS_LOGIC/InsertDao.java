
package BUSINESS_LOGIC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InsertDao
{
public static Connection c=null;
public static PreparedStatement ps=null;
			
			
		public static PreparedStatement  display(String password , String name,String email,String address) throws ClassNotFoundException 
		{
		    try {
		    	Class.forName("com.mysql.cj.jdbc.Driver");
		        Connection c = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/Library", "root", "692005");
		         ps = c.prepareStatement("insert into library values(?,?,?,?);");
		    
		        
		        ps.setString(1, password);
		        ps.setString(2, name);
			    
		        ps.setString(3, email);
			    
		        ps.setString(4, address);
			    
		    }
		    catch(Exception e)
		    {
		    	System.out.println(e);
		    }
		    
		return ps;
		
		}}