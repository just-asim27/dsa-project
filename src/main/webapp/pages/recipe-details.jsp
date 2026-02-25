<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.RecipeIngredient" %>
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
    <title>Recipe Details</title>
    <style>
        * { margin:0; padding:0; box-sizing:border-box; }
        
        body {
            font-family: 'Arial Black', Arial, sans-serif;
            background: url('<%= request.getContextPath() %>/images/dashboard-background.jpeg') center / cover no-repeat;
            min-height:100vh; padding:20px;
        }
        
        .header {
    			display: flex;
    			justify-content: space-between; 
    			align-items: center;           
    			margin-bottom: 30px;
    			gap: 20px;
		}

		.button-group-left {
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

        .user-info {
    		display: flex;
    		align-items: center;
    		gap: 15px;
    		margin-left: auto; 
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
        .title { text-align:center; font-size:42px; color:#8b5a2b; margin-bottom:35px; text-transform:uppercase; }
        .main-container { max-width:1400px; margin:0 auto; display:flex; gap:30px; }

        .table-wrapper { flex:1; background-color:#f5e6d3; border:3px solid #8b5a2b; border-radius:15px; overflow:hidden; box-shadow:0 8px 16px rgba(0,0,0,0.3); }
        table { width:100%; border-collapse:collapse; }
        th { background-color:#d4a574; color:#6d4423; padding:15px; text-align:center; font-size:16px; font-weight:bold; border-right:1px solid #c4a074; }
        th:last-child { border-right:none; }
        td { padding:12px 15px; text-align:center; border-right:1px solid #e8d4c0; color:#6d4423; font-weight:bold; }
        td:last-child { border-right:none; }
        tbody tr { border-bottom:1px solid #e8d4c0; }
        tbody tr:last-child { border-bottom:none; }
        tbody tr:hover { background-color:#efe8df; }

        .scroll-area { max-height:350px; overflow-y:auto; }
        .scroll-area::-webkit-scrollbar { width:12px; }
        .scroll-area::-webkit-scrollbar-track { background:#e8d4c0; }
        .scroll-area::-webkit-scrollbar-thumb { background:#d4a574; border-radius:6px; }
        .scroll-area::-webkit-scrollbar-thumb:hover { background:#c4a074; }

        .total-value-bar { background-color:#d4a574; padding:15px; text-align:center; font-size:18px; font-weight:bold; color:#6d4423; border-top:2px solid #c4a074; }

        .button-group-top { position:absolute; top:30px; left:30px; display:flex; gap:15px; }
        .icon-button { width:50px; height:50px; background-color:#A0522D; border:3px solid #8B4513; border-radius:50%; display:flex; justify-content:center; align-items:center; text-decoration:none; color:white; transition:all 0.3s ease; box-shadow:0 4px 8px rgba(0,0,0,0.2); }
        .icon-button:hover { background-color:#8B4513; transform:scale(1.1); }
        .icon-button svg { width:28px; height:28px; fill:white; transition:transform 0.3s ease; }
        .icon-button:hover svg { transform:translateY(-2px); }

        @media (max-width:768px) {
            .title { font-size:34px; }
            .main-container { flex-direction:column; }
        }
    </style>
</head>
<body>

    <div class="header">
    <div class="button-group-left">
        <a href="<%= request.getContextPath() %>/BakeryItemController" class="icon-button">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                <path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
            </svg>
        </a>
        <a href="<%= request.getContextPath() %>/pages/dashboard.jsp" class="icon-button">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
                <path d="M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z"/>
            </svg>
        </a>
    </div>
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

    <h1 class="title">Recipe Details</h1>

    <div class="main-container">
        <div class="table-wrapper">
            <%
                ArrayList<RecipeIngredient> recipeList = 
                    (ArrayList<RecipeIngredient>) request.getAttribute("recipeList");
                Double totalCost = (Double) request.getAttribute("totalRecipeCost");

                if (recipeList == null || recipeList.isEmpty()) {
            %>
                <div class="empty-message">
                    No ingredients found for this recipe.
                </div>
            <%
                } else {
            %>
                <div class="scroll-area">
                    <table>
                        <thead>
                            <tr>
                                <th>INGREDIENT</th>
                                <th>UNIT</th>
                                <th>UNIT PRICE</th>
                                <th>REQUIRED QUANTITY</th>
                                <th>TOTAL COST</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                for (RecipeIngredient ingredient : recipeList) {
                            %>
                                <tr>
                                    <td><%= ingredient.getName() %></td>
                                    <td><%= ingredient.getUnit() %></td>
                                    <td>$<%= ingredient.getUnitPrice() %></td>
                                    <td><%= ingredient.getRequiredQuantity() %></td>
                                    <td>$<%= String.format("%.2f", ingredient.getTotalCost()) %></td>
                                </tr>
                            <%
                                }
                            %>
                        </tbody>
                    </table>
                </div>
                <div class="total-value-bar">
                    TOTAL RECIPE COST: $<%= totalCost != null ? String.format("%.2f", totalCost) : 0.00 %>
                </div>
            <%
                }
            %>
        </div>
    </div>
</body>
</html>