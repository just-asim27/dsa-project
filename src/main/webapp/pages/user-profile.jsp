<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
        return;
    }
%>    
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Profile</title>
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
            background: url('${pageContext.request.contextPath}/images/dashboard-background.jpeg') center/cover no-repeat;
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

        .profile-container {
            background-color: #6B4423;
            padding: 40px 50px;
            border-radius: 25px;
            border: 8px solid #D4AF8A;
            box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
            width: 100%;
            max-width: 650px;
            display: flex;
            gap: 40px;
            align-items: center;
        }

        .profile-avatar {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 15px;
        }

        .avatar-circle {
            width: 120px;
            height: 120px;
            background-color: #D4AF8A;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 60px;
            color: #6B4423;
        }

        .username-display {
            color: white;
            font-size: 18px;
            font-weight: bold;
        }

        .profile-info {
            flex: 1;
        }

        .profile-title {
            color: white;
            font-size: 32px;
            font-weight: bold;
            margin-bottom: 30px;
        }

        .info-item {
            margin-bottom: 20px;
            color: white;
        }

        .info-label {
            font-size: 18px;
            font-weight: bold;
        }

        .info-value {
            font-size: 20px;
            margin-left: 10px;
        }

        .button-group {
            display: flex;
            gap: 20px;
            margin-top: 35px;
            justify-content: flex-end;
        }

        .btn {
            padding: 12px 30px;
            font-size: 16px;
            font-weight: bold;
            border: none;
            border-radius: 15px;
            text-decoration: none;
            transition: all 0.3s ease;
            cursor: pointer;
            display: inline-block;
        }

        .btn-update {
            background-color: white;
            color: #333;
        }

        .btn-update:hover {
            background-color: #F5DEB3;
            transform: scale(1.05);
        }

        .btn-delete {
            background-color: white;
            color: #333;
        }

        .btn-delete:hover {
            background-color: #F5DEB3;
            transform: scale(1.05);
        }

        .profile-icon {
            width: 120px;           
            height: 120px;
            background-color: #d4a574;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 6px 12px rgba(0,0,0,0.3);  
        }

        .profile-icon:hover {
            background-color: #c09363;
            transform: scale(1.12);  
            box-shadow: 0 10px 20px rgba(0,0,0,0.35);
        }

        .profile-icon svg {
            width: 60px;   
            height: 60px;
            fill: #f5e6d3;
            transition: transform 0.3s ease;
        }

        .profile-icon:hover svg {
            transform: translateY(-3px); 
        }
    </style>
</head>
<body>
    <div class="button-group-top">
        <a href="${pageContext.request.contextPath}/pages/dashboard.jsp" class="icon-button">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                <path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
            </svg>
        </a>
    </div>
    <div class="profile-container">
        <div class="profile-avatar">
            <div class="profile-icon" onclick="location.href='<%= request.getContextPath() %>/pages/user-profile.jsp'">
                <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                    <path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/>
                </svg>
            </div>
            <div class="username-display"><%="@" + user.getUsername() %></div>
        </div>
        <div class="profile-info">
            <h1 class="profile-title">User Profile</h1>

            <div class="info-item">
                <span class="info-label">Name:</span>
                <span class="info-value"><%= user.getName() %></span>
            </div>

            <div class="info-item">
                <span class="info-label">Password:</span>
                <span class="info-value">
                    <%
                        String maskedPassword = "";

                        if (user != null && user.getPassword() != null) {
                            maskedPassword = user.getPassword().replaceAll(".", "*");
                        }
                    %>
                    <%= maskedPassword %>
                </span>
            </div>

            <div class="info-item">
                <span class="info-label">Revenue:</span>
                <span class="info-value">$<%=String.format("%.2f", user.getRevenue()) %></span>
            </div>

            <div class="button-group">
                <a href="${pageContext.request.contextPath}/pages/update-profile.jsp" class="btn btn-update">Update Profile</a>
                <a href="${pageContext.request.contextPath}/pages/confirmation.jsp" class="btn btn-delete">Delete Profile</a>
            </div>
        </div>
    </div>
</body>
</html>