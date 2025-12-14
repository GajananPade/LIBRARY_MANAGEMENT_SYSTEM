<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Issue Book</title>
    <style>
        /* General Body Styling */
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        /* Form Container */
        .issue-container {
            background: #ffffff;
            padding: 40px 50px;
            border-radius: 15px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            width: 400px;
            text-align: center;
        }

        /* Heading */
        .issue-container h2 {
            margin-bottom: 30px;
            color: #333;
            font-size: 28px;
        }

        /* Input Fields */
        input[type="text"], input[type="date"] {
            width: 100%;
            padding: 12px 15px;
            margin: 10px 0 20px 0;
            border: 1px solid #ccc;
            border-radius: 8px;
            box-sizing: border-box;
            font-size: 16px;
            transition: border-color 0.3s;
        }

        input[type="text"]:focus, input[type="date"]:focus {
            border-color: #6a11cb;
            outline: none;
            box-shadow: 0 0 5px rgba(106, 17, 203, 0.5);
        }

        /* Submit Button */
        input[type="submit"] {
            background-color: #6a11cb;
            color: white;
            padding: 12px 20px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            width: 100%;
            font-size: 18px;
            transition: background-color 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #2575fc;
        }

        /* Optional Message/Info */
        .message {
            margin-top: 15px;
            font-size: 14px;
            color: #555;
        }

        /* Responsive */
        @media screen and (max-width: 450px) {
            .issue-container {
                width: 90%;
                padding: 30px 20px;
            }
        }
    </style>
</head>
<body>
    <div class="issue-container">
        <h2>Issue a Book</h2>
        <form action="Issuebook"method="post">
            <input type="text" name="uname" placeholder="User Name" required>
            <input type="text" name="book" placeholder="Book Name" required>
            <input type="submit" value="Issue Book">
        </form>
        <div class="message">Library Management System</div>
    </div>
</body>
</html>