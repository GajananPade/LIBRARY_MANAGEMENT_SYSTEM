<%@ page import="java.sql.*" %>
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
<th>Book ID</th>
<th>Book Name</th>
<th>Book Author</th>
<th>Book Price</th>
<th>Book Edition</th>
<th>Book Status</th>

</tr>

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Library","root","692005");
    ps = c.prepareStatement("select * from books");
    rs = ps.executeQuery();

    while(rs.next()) {
        String id = rs.getString(1);
        String name = rs.getString(2);
        String author = rs.getString(3);
        String price = rs.getString(4);
        String edition = rs.getString(5);
        String status = rs.getString(6);

%>
<tr>
<td><%=id %></td>
<td><%=name %></td>
<td><%=author %></td>
<td><%=price %></td>
<td><%=edition %></td>
<td><%=status %></td>

</tr>
<%
    }
} catch(Exception e) {
    out.println(e);
}
%>
</table>
</body>
</html>