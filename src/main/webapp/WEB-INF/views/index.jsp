<!DOCTYPE html>
<html>
<head>
  <title>Udyoga Setu Job Portal</title>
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

    .container {
      background-color: #fff;
      padding: 40px;
      border-radius: 16px;
      box-shadow: 0 6px 20px rgba(0, 0, 0, 0.15);
      text-align: center;
      width: 400px;
      max-width: 90%;
      transition: transform 0.3s ease-in-out;
    }

    .container:hover {
      transform: scale(1.02);
    }

    h2 {
      color: #2c3e50;
      margin-bottom: 20px;
      font-size: 26px;
      line-height: 1.3;
    }

    input[type="text"] {
      width: 85%;
      padding: 10px;
      margin: 10px 0;
      border: 1px solid #ccc;
      border-radius: 8px;
      font-size: 16px;
      outline: none;
      transition: 0.2s;
    }

    input[type="text"]:focus {
      border-color: #4a90e2;
      box-shadow: 0 0 6px rgba(74, 144, 226, 0.4);
    }

    button {
      background: #4a90e2;
      color: white;
      padding: 10px 20px;
      border: none;
      border-radius: 8px;
      font-size: 16px;
      cursor: pointer;
      transition: background 0.3s;
      width: 90%;
    }

    button:hover {
      background: #357ABD;
    }

    .footer {
      margin-top: 15px;
      font-size: 13px;
      color: #555;
    }

    .logo {
      font-weight: bold;
      color: #4a90e2;
      font-size: 18px;
      margin-bottom: 10px;
    }
  </style>
</head>

<body>
  <div class="container">
    <div class="logo"> Udyoga Setu Job Portal</div>
    <h2>Find Jobs Easily</h2>
    <form action="search-jobs" method="get">
      <input type="text" name="jobTitle" placeholder="Enter Job Title (e.g. Java Developer)" required><br>
      <input type="text" name="jobLocation" placeholder="Enter Location (e.g. Hyderabad)" required><br>
      <button type="submit"> Search Jobs</button>
    </form>
    <div class="footer">
      Helping graduates find city opportunities 
    </div>
  </div>
</body>
</html>
