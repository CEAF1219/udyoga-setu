<!DOCTYPE html>
<html>
<head>
    <title>Signup - Udyoga Setu</title>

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

        .signup-container {
            background-color: #fff;
            padding: 34px;
            border-radius: 16px;
            width: 420px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.15);
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
            font-size: 26px;
            color: #2c3e50;
        }

        input {
            width: 85%;
            padding: 10px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 16px;
            outline: none;
        }

        input:focus {
            border-color: #4a90e2;
            box-shadow: 0 0 6px rgba(74,144,226,0.4);
        }

        button {
            width: 90%;
            padding: 12px;
            background: #4a90e2;
            color: #fff;
            border: none;
            font-size: 16px;
            border-radius: 8px;
            margin-top: 12px;
            cursor: pointer;
        }

        button:hover {
            background: #357ABD;
        }

        .back-link {
            margin-top: 15px;
            display: block;
            color: #333;
            font-size: 14px;
            text-decoration: none;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

<div class="signup-container">
    <h2>Create Your Account</h2>

    <form action="register-user" method="post">

        <input type="text" name="firstName" placeholder="First Name" required>

        <input type="text" name="surname" placeholder="Surname" required>

        <input type="email" name="email" placeholder="Email Address" required>

        <input type="text" name="mobile" placeholder="Mobile Number" required minlength="10" maxlength="10" pattern="[0-9]{10}">

        <input type="password" name="password" placeholder="Password" required minlength="6">

        <input type="password" name="confirmPassword" placeholder="Confirm Password" required minlength="6">

        <button type="submit">Signup</button>
    </form>

    <a href="login" class="back-link">Already have an account? Login</a>
</div>

</body>
</html>
