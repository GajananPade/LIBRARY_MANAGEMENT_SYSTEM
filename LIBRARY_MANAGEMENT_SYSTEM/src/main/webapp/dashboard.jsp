<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String username = (String) session.getAttribute("uname");
    if(username == null){
        response.sendRedirect("index.jsp");
    }
   
%>

<!DOCTYPE html>
<html>
<head>
    <title>Library Dashboard</title>

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
        }

        .header {
            background: #2d3436;
            color: white;
            padding: 18px;
            text-align: center;
            font-size: 28px;
            letter-spacing: 1px;
            box-shadow: 0px 3px 10px rgba(0,0,0,0.2);
        }

        .welcome {
            text-align: center;
            margin-top: 20px;
            font-size: 24px;
            color: #2d3436;
            font-weight: 600;
        }

        .container {
            width: 90%;
            margin: 40px auto;
            display: grid;
            gap: 30px;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 16px;
            text-align: center;
            box-shadow: 0 4px 15px rgba(0,0,0,0.15);
            transition: 0.3s;
        }

        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 25px rgba(0,0,0,0.3);
        }

        .card h2 {
            margin-bottom: 15px;
            color: #0984e3;
        }

        .card a {
            display: inline-block;
            padding: 10px 18px;
            background: #0984e3;
            color: white;
            text-decoration: none;
            border-radius: 10px;
            margin-top: 10px;
            font-weight: 500;
        }

        .card a:hover {
            background: #0652DD;
        }

        .logout {
            margin-top: 40px;
            text-align: center;
        }

        .logout a {
            padding: 12px 25px;
            background: crimson;
            color: white;
            text-decoration: none;
            border-radius: 10px;
            font-size: 16px;
        }

        .logout a:hover {
            background: darkred;
        }
    </style>

</head>
<body>

    <div class="header">📚 LIBRARY MANAGEMENT SYSTEM</div>

    <div class="welcome">Welcome, <%= username %> 👋</div>

    <div class="container">

        <div class="card">
            <h2>View All Books</h2>
            <p>Browse all available books in the library.</p>
            <a href="viewBooks.jsp">Open</a>
        </div>

        <div class="card">
            <h2>Search Books</h2>
            <p>Find books by name, author or category.</p>
            <a href="Serach.jsp">Search</a>
        </div>

        <div class="card">
            <h2>Issue Book</h2>
            <p>Request a book for issuing.</p>
            <a href="IssueBooks.jsp">Request Issue</a>
        </div>

        <div class="card">
            <h2>Issued Books</h2>
            <p>View books you have borrowed.</p>
            <a href="IssuedBooks.jsp">View</a>
        </div>

        <div class="card">
            <h2>Return Book</h2>
            <p>Send return request for issued books.</p>
            <a href="returnBook.jsp">Return</a>
        </div>
        
        <div class="card">
            <h2>View Due</h2>
            <p>Check the due of the Book</p>
            <a href="CheckDue.jsp">Search</a>
        </div>
        

    </div>

    <div class="logout">
        <a href="Logout">Logout</a>
    </div>

</body>
</html>