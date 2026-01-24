<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Index</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: url('${pageContext.request.contextPath}/images/index-background.png') center/cover no-repeat;
        }

        .button-container {
            display: flex;
            gap: 30px;
            position: absolute;
            bottom: 50px;
            left: 50%;
            transform: translateX(-50%);
        }

        .btn {
            padding: 12px 40px;
            font-size: 18px;
            font-weight: bold;
            border: 2px solid #8B4513;
            border-radius: 25px;
            text-decoration: none;
            transition: all 0.3s ease;
            cursor: pointer;
            display: inline-block;
        }

        .btn-login {
            background-color: #F5DEB3;
            color: #333;
        }

        .btn-login:hover {
            background-color: #DEB887;
            transform: scale(1.05);
        }

        .btn-signup {
            background-color: #8B4513;
            color: white;
        }

        .btn-signup:hover {
            background-color: #6B3410;
            transform: scale(1.05);
        }
    </style>
</head>
<body>
    <div class="button-container">
        <a href="${pageContext.request.contextPath}/pages/login.jsp" class="btn btn-login">Login</a>
        <a href="${pageContext.request.contextPath}/pages/signup.jsp" class="btn btn-signup">Sign Up</a>
    </div>
</body>
</html>