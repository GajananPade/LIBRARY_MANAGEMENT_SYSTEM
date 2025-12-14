<%@ page import="java.sql.*" %>
<%@ page import ="jakarta.servlet.http.*" %>
<%! 
Connection c;
PreparedStatement ps;
ResultSet rs;
%>
<html>
<head>
<title>List of all books:</title>

<style>

th{
background-color:yellow;
color:red;
font-style:italic;
font-size:25px;

}
table
{

text-align:center;

border-color:green;

}

td{

color:black;
background-color:violet;
font-style:italic;
font-size:20px;


}

body
{

background-color:skyblue}

</style>
</head>
<body>
<table border="5">
<tr>
<th>UserName</th>
<th>BookName</th>

<th>Book_IssueDate</th>
<th>Book_Status</th>
<th>User_Book_ReturnDate</th>
<th>Book_RetunDue</th>


</tr>

<%
try {

HttpSession s=request.getSession();
String uname=(String)s.getAttribute("uname");
	Class.forName("com.mysql.cj.jdbc.Driver");
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Library","root","692005");
    ps = c.prepareStatement("select * from IssuedBooks where username=?;");
    ps.setString(1, uname);
    rs = ps.executeQuery();
   boolean found=false;
    while(rs.next()) {
        found=true;
String uname1=rs.getString(1);
String bookName=rs.getString(2);
Date d= rs.getDate(3);

String status =rs.getString(4);
Date d1= rs.getDate(5);
 int Due=rs.getInt(6);

%>
<tr>
<td><%=uname %></td>
<td><%=bookName %></td>
<td><%=d %></td>
<td><%=status %></td>
<td><%=d1 %></td>
<td><%= Due %>


</tr>
<%
    }
    if(!found)
    {
    	out.println("Sorry you not issue any book of our library!");
    
}
} catch(Exception e) {
    out.println(e);
}
%>
</table>
</body>
</html>