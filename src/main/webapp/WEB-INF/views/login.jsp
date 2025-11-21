<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Udyoga Setu</title>
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .login-container {
            background: #fff;
            width: 380px;
            padding: 35px;
            border-radius: 16px;
            text-align: center;
            box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        }

        h2 {
            margin-bottom: 25px;
            color: #2c3e50;
        }

        input[type="text"], input[type="password"] {
            width: 90%;
            padding: 12px;
            margin: 10px 0;
            border-radius: 8px;
            border: 1px solid #ccc;
            font-size: 15px;
        }

        input[type="text"]:focus,
        input[type="password"]:focus {
            border-color: #4a90e2;
            box-shadow: 0 0 6px rgba(74,144,226,0.4);
            outline: none;
        }

        button {
            width: 95%;
            padding: 12px;
            background: #4a90e2;
            border: none;
            border-radius: 8px;
            color: white;
            font-size: 16px;
            cursor: pointer;
            margin-top: 10px;
        }

        button:hover {
            background: #357ABD;
        }

        .signup-text {
            margin-top: 15px;
            font-size: 14px;
        }

        .signup-text a {
            color: #4a90e2;
            text-decoration: none;
        }

        .back-home {
            margin-top: 10px;
            display: inline-block;
            font-size: 13px;
            color: #555;
            text-decoration: none;
        }

        .back-home:hover {
            color: #333;
        }

    </style>
</head>
<body>

    <div class="login-container">
        <h2>Login</h2>

        <form action="login" method="post">
            <input type="text" name="email" placeholder="Enter Email or Mobile" required><br>
            <input type="password" name="password" placeholder="Enter Password" required><br>

            <button type="submit">Login</button>
        </form>

        <div class="signup-text">
            Don’t have an account?
            <a href="signup">Signup</a>
        </div>

        <a href="index.jsp" class="back-home">← Back to Home</a>
    </div>

</body>
</html>
