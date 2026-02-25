<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Signup</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: url('${pageContext.request.contextPath}/images/signup-background.jpeg') center/cover no-repeat;
            position: relative;
            padding: 20px;
        }
        .button-group-top {
            position: absolute;
            top: 30px;
            left: 30px;
            display: flex;
            gap: 15px;
        }

        .icon-button {
            width: 50px;
            height: 50px;
            background-color: #A0522D;
            border: 3px solid #8B4513;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            text-decoration: none;
            color: white;
            transition: all 0.3s ease;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .icon-button:hover {
            background-color: #8B4513;
            transform: scale(1.1);
        }

        .icon-button svg {
            width: 28px;
            height: 28px;
            fill: white;
            transition: transform 0.3s ease;
        }

        .icon-button:hover svg {
            transform: translateY(-2px);
        }

        .error-container {
    			position: absolute;
    			top: 30px;
    			right: 30px;
    			width: 280px;
    			padding: 15px 20px;
    			background-color: #F5DEB3;
    			border: 3px solid #D2691E;
    			border-radius: 15px;
    			box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);

    			opacity: 0;
    			transform: translateY(-6px);
    			pointer-events: none;

    			transition:
        			opacity 0.12s ease-out,
        			transform 0.12s ease-out;
		}

		.error-container.show {
    			opacity: 1;
    			transform: translateY(0);
    			pointer-events: auto;
		}

        .error-header {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 8px;
        }

        .error-icon {
            font-size: 20px;
            color: #DC143C;
        }

        .error-title {
            font-weight: bold;
            color: #DC143C;
            font-size: 16px;
        }

        .error-message {
            color: #333;
            font-size: 14px;
            line-height: 1.4;
        }

        .signup-container {
            background-color: #6B4423;
            padding: 50px 60px;
            border-radius: 25px;
            border: 8px solid #D4AF8A;
            box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
            width: 100%;
            max-width: 450px;
            text-align: center;
            margin-left: 100px;
        }

        .signup-title {
            color: white;
            font-size: 28px;
            font-weight: bold;
            margin-bottom: 40px;
        }

        .form-group {
            margin-bottom: 25px;
            text-align: left;
        }

        .form-label {
            color: white;
            font-size: 18px;
            font-weight: bold;
            display: block;
            margin-bottom: 10px;
        }

        .form-input {
            width: 100%;
            padding: 12px 15px;
            border: none;
            border-radius: 15px;
            font-size: 16px;
            background-color: #D4AF8A;
            color: black;
        }

        .form-input::placeholder {
            color: black;
        }

        .form-input:focus {
            outline: none;
            background-color: #E8C8A0;
            box-shadow: 0 0 5px rgba(212, 175, 138, 0.5);
        }

        .signup-button {
            width: 100%;
            padding: 12px;
            background-color: white;
            color: #333;
            border: none;
            border-radius: 15px;
            font-size: 18px;
            font-weight: bold;
            cursor: pointer;
            transition: all 0.3s ease;
            margin-top: 15px;
        }

        .signup-button:hover {
            background-color: #F5DEB3;
            transform: scale(1.02);
        }

        .signup-button:active {
            transform: scale(0.98);
        }
    </style>
</head>
<body>
    <div class="button-group-top">
        <a href="${pageContext.request.contextPath}/index.jsp" class="icon-button">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                <path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
            </svg>
        </a>
    </div>

    <%
        String error = (String) request.getAttribute("error");
        boolean hasError = error != null && !error.isEmpty();
    %>
    <div class="error-container <%= hasError ? "show" : "" %>">
        <div class="error-header">
            <span class="error-icon">⚠</span>
            <span class="error-title">Error Message</span>
        </div>
        <div class="error-message">
            <%= hasError ? error : "" %>
        </div>
    </div>

    <div class="signup-container">
        <h1 class="signup-title">Bake & Sell Tycoon</h1>

        <form action="<%= request.getContextPath() %>/UserController" method="POST">
            <input type="hidden" name="action" value="signup">

            <div class="form-group">
                <label class="form-label">Name:</label>
                <input type="text" name="name" class="form-input" placeholder="Enter your full name" required>
            </div>

            <div class="form-group">
                <label class="form-label">Username:</label>
                <input type="text" name="username" class="form-input" placeholder="Enter your username" required>
            </div>

            <div class="form-group">
                <label class="form-label">Password:</label>
                <input type="password" name="password" class="form-input" placeholder="Enter your password" required>
            </div>

            <div class="form-group">
                <label class="form-label">Confirm Password:</label>
                <input type="password" name="confirmPassword" class="form-input" placeholder="Confirm your password" required>
            </div>

            <button type="submit" class="signup-button">Sign Up</button>
        </form>
    </div>
<script>
document.addEventListener("DOMContentLoaded", () => {
    const errorBox = document.querySelector(".error-container.show");
    if (!errorBox) return;

    setTimeout(() => {
        errorBox.classList.remove("show");
    }, 1200);
});
</script>       
</body>
</html>