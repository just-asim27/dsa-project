<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    <title>Dashboard</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Arial Black', Arial, sans-serif;
            background: url('<%= request.getContextPath() %>/images/dashboard-background.jpeg') center / cover no-repeat;
            min-height: 100vh;
            padding: 20px;
        }
        
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }

        .logout-btn {
    			background-color: #8b5a2b;
    			color: #f5e6d3;
    			padding: 10px 30px;
    			border-radius: 50px;
    			font-size: 18px;
    			font-weight: bold;
    			border: none;
    			outline: none;
    			cursor: pointer;
    			box-shadow: 0 6px 12px rgba(0, 0, 0, 0.35);
    			transition: all 0.3s ease;
		}

		.logout-btn:hover {
    			background-color: #6d4423;
    			transform: translateY(-2px);
		}

		.logout-btn:active {
    			transform: translateY(0);
    			box-shadow: 0 3px 6px rgba(0, 0, 0, 0.3);
		}

        .user-info {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        .user-name,
        .user-revenue {
            color: #8b5a2b;
            font-size: 20px;
            font-weight: bold;
            text-transform: uppercase;
        }

        .profile-icon {
            width: 60px;
            height: 60px;
            background-color: #d4a574;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            cursor: pointer;
        }

        .profile-icon svg {
            width: 35px;
            height: 35px;
            fill: #f5e6d3;
        }
        
        .profile-icon {
    			width: 60px;
    			height: 60px;
    			background-color: #d4a574;
    			border-radius: 50%;
    			display: flex;
    			justify-content: center;
    			align-items: center;
    			cursor: pointer;
    			transition: all 0.3s ease;
    			box-shadow: 0 4px 8px rgba(0,0,0,0.25);
		}

		.profile-icon:hover {
    			background-color: #c09363;
    			transform: scale(1.08);
    			box-shadow: 0 8px 16px rgba(0,0,0,0.35);
		}

		.profile-icon svg {
    			width: 35px;
    			height: 35px;
    			fill: #f5e6d3;
    			transition: transform 0.3s ease;
		}

		.profile-icon:hover svg {
    			transform: translateY(-2px);
		}
				
        .title {
            text-align: center;
            font-size: 42px;
            color: #8b5a2b;
            margin-bottom: 35px;
            text-transform: uppercase;
        }
        
        .dashboard-container {
            display: flex;
            justify-content: center;
            gap: 30px;
            flex-wrap: wrap;
            max-width: 1200px;
            margin: 0 auto;
        }

        .card {
            background-color: #6d4423;
            border-radius: 25px;
            padding: 22px;
            width: 320px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.4);
            text-align: center;
            transition: 0.3s;
        }

        .card:hover {
            transform: translateY(-5px);
        }

        .card-image {
            width: 100%;
            height: 200px;
            background-color: #f5e6d3;
            border-radius: 18px;
            margin-bottom: 18px;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card-image img {
            width: 85%;
            height: 85%;
            object-fit: contain;
        }

        .card-title {
            color: #f5e6d3;
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 15px;
        }

        .card-btn {
            background-color: #f5e6d3;
            color: #6d4423;
            padding: 12px 40px;
            border-radius: 50px;
            font-size: 20px;
            font-weight: bold;
            text-decoration: none;
            display: inline-block;
            transition: 0.3s;
        }

        .card-btn:hover {
            background-color: #e5d6c3;
        }
        @media (max-width: 768px) {
            .title {
                font-size: 34px;
            }
            .card {
                width: 100%;
            }
        }
    </style>
</head>

<body>

    <div class="header">
        <form action="<%= request.getContextPath() %>/UserController" method="post">
    		<input type="hidden" name="action" value="logout">
    		<button type="submit" class="logout-btn">Logout</button>
		</form>

        <div class="user-info">
            <div>
                <div class="user-name">Name: <%= user.getName() %></div>
                <div class="user-revenue">Revenue: $<%= String.format("%.2f", user.getRevenue()) %></div>
            </div>
            <div class="profile-icon" onclick="location.href='<%= request.getContextPath() %>/pages/user-profile.jsp'">
                <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                    <path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/>
                </svg>
            </div>
        </div>
    </div>

    <h1 class="title">Dashboard</h1>

    <div class="dashboard-container">

        <div class="card">
            <div class="card-image">
                <img src="<%= request.getContextPath() %>/images/inventory.jpg" alt="Inventory">
            </div>
            <div class="card-title">Inventory</div>
            <a href="<%= request.getContextPath() %>/InventoryController" class="card-btn">View</a>
        </div>

        <div class="card">
            <div class="card-image">
                <img src="<%= request.getContextPath() %>/images/production-area.jpg" alt="Production Area">
            </div>
            <div class="card-title">Production Area</div>
            <a href="<%= request.getContextPath() %>/BakeryItemController" class="card-btn">Go</a>
        </div>

        <div class="card">
            <div class="card-image">
                <img src="<%= request.getContextPath() %>/images/bakery-shop.jpeg" alt="Bakery Shop">
            </div>
            <div class="card-title">Bakery Shop</div>
            <a href="<%= request.getContextPath() %>/BakeryShopItemController" class="card-btn">View</a>
        </div>

    </div>

</body>
</html>