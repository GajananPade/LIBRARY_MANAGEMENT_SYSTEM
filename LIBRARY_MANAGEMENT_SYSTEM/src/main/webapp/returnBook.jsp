<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Return Book</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #e3f2fd, #bbdefb);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            background: white;
            width: 420px;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0px 4px 12px rgba(0,0,0,0.15);
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
            color: #0d47a1;
            letter-spacing: 1px;
            font-size: 24px;
        }

        label {
            float: left;
            font-weight: bold;
            margin-top: 10px;
            margin-bottom: 5px;
            color: #0d47a1;
        }

        input[type="text"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #90caf9;
            border-radius: 6px;
            font-size: 15px;
            outline: none;
            transition: 0.2s;
        }

        input[type="text"]:focus {
            border-color: #0d47a1;
            box-shadow: 0px 0px 5px #64b5f6;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #0d47a1;
            color: white;
            border: none;
            font-size: 16px;
            border-radius: 6px;
            margin-top: 20px;
            cursor: pointer;
            transition: 0.3s;
        }

        button:hover {
            background: #1565c0;
        }

        .info-text {
            margin-top: 10px;
            font-size: 14px;
            color: #555;
        }

    </style>
</head>

<body>

<div class="container">
    <h2>📘 Return Book</h2>

    <form action="returnBook" method="post">

        <label>User Name:</label>
        <input type="text" name="uname" required placeholder="Enter user name">

        <label>Issued Book Name:</label>
        <input type="text" name="book" required placeholder="Enter issued book name">

        <button type="submit">Return Book</button>

        <p class="info-text">Please ensure the book name is correct before returning.</p>

    </form>
</div>

</body>
</html>