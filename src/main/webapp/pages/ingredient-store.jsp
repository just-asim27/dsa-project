<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Ingredient" %>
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
    <title>Ingredient Store</title>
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

        .title {
            text-align: center;
            font-size: 42px;
            color: #8b5a2b;
            margin-bottom: 35px;
            text-transform: uppercase;
        }

        .main-container {
            max-width: 1400px;
            margin: 0 auto;
            display: flex;
            gap: 30px;
        }

        .store-section {
            flex: 1;
        }

        .table-wrapper {
            background-color: #f5e6d3;
            border: 3px solid #8b5a2b;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
        }

        .scroll-area {
            max-height: 420px;
            overflow-y: auto;
        }

        .scroll-area::-webkit-scrollbar {
            width: 12px;
        }

        .scroll-area::-webkit-scrollbar-track {
            background: #e8d4c0;
        }

        .scroll-area::-webkit-scrollbar-thumb {
            background: #d4a574;
            border-radius: 6px;
        }

        .scroll-area::-webkit-scrollbar-thumb:hover {
            background: #c4a074;
        }

        .scroll-area::-webkit-scrollbar {
            width: 12px;
        }

        .scroll-area::-webkit-scrollbar-track {
            background: #e8d4c0;
        }

        .scroll-area::-webkit-scrollbar-thumb {
            background: #d4a574;
            border-radius: 6px;
        }

        .scroll-area::-webkit-scrollbar-thumb:hover {
            background: #c4a074;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background-color: #d4a574;
            color: #6d4423;
            padding: 15px;
            text-align: center;
            font-size: 16px;
            font-weight: bold;
            border-right: 1px solid #c4a074;
            position: sticky;
            top: 0;
            z-index: 10;
        }

        th:last-child {
            border-right: none;
        }

        td {
            padding: 12px 15px;
            text-align: center;
            border-right: 1px solid #e8d4c0;
            color: #6d4423;
            font-weight: bold;
        }

        td:last-child {
            border-right: none;
        }

        tbody tr {
            border-bottom: 1px solid #e8d4c0;
        }

        tbody tr:last-child {
            border-bottom: none;
        }

        tbody tr:hover {
            background-color: #efe8df;
        }

        .qty-input {
            width: 80px;
            padding: 8px;
            border-radius: 8px;
            border: 2px solid #8b5a2b;
            text-align: center;
            font-weight: bold;
            color: #6d4423;
        }

        .qty-input:focus {
            outline: none;
            background-color: #e8c8a0;
        }

        .buy-btn {
            background-color: #8b5a2b;
            color: #f5e6d3;
            padding: 10px 25px;
            border: none;
            border-radius: 15px;
            font-size: 14px;
            font-weight: bold;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .buy-btn:hover {
            background-color: #6d4423;
            transform: translateY(-2px);
        }

        .buy-btn:active {
            transform: translateY(0);
        }

        .sidebar {
            width: 300px;
        }

        .sort-section {
            background-color: #6d4423;
            padding: 20px;
            border-radius: 15px;
            box-shadow: 0 6px 12px rgba(0, 0, 0, 0.35);
        }

        .sort-label {
            color: #f5e6d3;
            font-size: 14px;
            font-weight: bold;
            display: block;
            margin-bottom: 12px;
            text-transform: uppercase;
        }

        .sort-select {
            width: 100%;
            padding: 10px;
            background-color: #d4a574;
            border: 2px solid #8b5a2b;
            border-radius: 8px;
            color: #6d4423;
            font-weight: bold;
            cursor: pointer;
            margin-bottom: 12px;
        }

        .sort-select:focus {
            outline: none;
            background-color: #e8c8a0;
        }

        .apply-button {
            width: 100%;
            padding: 12px;
            background-color: #f5e6d3;
            color: #6d4423;
            border: none;
            border-radius: 10px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .apply-button:hover {
            background-color: #e5d6c3;
            transform: translateY(-2px);
        }

        .apply-button:active {
            transform: translateY(0);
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

        @media (max-width: 768px) {
            .title {
                font-size: 34px;
            }
            .main-container {
                flex-direction: column;
            }
            .sidebar {
                width: 100%;
            }
        }
    </style>
</head>
<body>

    <div class="header">
    <div class="button-group-left">
        <a href="<%= request.getContextPath() %>/InventoryController" class="icon-button">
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

    <h1 class="title">Ingredient Store</h1>

    <div class="main-container">
        <div class="store-section">
            <div class="table-wrapper">
                <div class="scroll-area">
                    <table>
                        <thead>
                            <tr>
                                <th>INGREDIENT</th>
                                <th>UNIT</th>
                                <th>UNIT PRICE</th>
                                <th>QUANTITY</th>
                                <th>ACTION</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                ArrayList<Ingredient> ingredients = 
                                    (ArrayList<Ingredient>) request.getAttribute("ingredients");
                                
                                if (ingredients == null || ingredients.isEmpty()) {
                            %>
                                <tr>
                                    <td colspan="5" style="padding: 40px;">No ingredients available</td>
                                </tr>
                            <%
                                } else {
                                    for (Ingredient ingredient : ingredients) {
                            %>
                                <tr>
                                    <td><%= ingredient.getName() %></td>
                                    <td><%= ingredient.getUnit() %></td>
                                    <td>$<%= ingredient.getUnitPrice() %></td>
                                    <td>
                                        <input type="number" class="qty-input" min="1" value="1" data-ingredient-id="<%= ingredient.getIngredientId() %>">
                                    </td>
                                    <td>
                                        <form action="<%= request.getContextPath() %>/IngredientController" method="POST" style="display: inline;">
                                            <input type="hidden" name="action" value="buyIngredient">
                                            <input type="hidden" name="ingredientId" value="<%= ingredient.getIngredientId() %>">
                                            <input type="hidden" name="quantity" class="qty-hidden" value="1">
                                            <button type="submit" class="buy-btn">BUY</button>
                                        </form>
                                    </td>
                                </tr>
                            <%
                                    }
                                }
                            %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        <div class="sidebar">
        <div class="sort-section">
            <form action="<%= request.getContextPath() %>/IngredientController" method="POST">
                <input type="hidden" name="action" value="sortIngredients">

                <label class="sort-label">Sort by Unit Price</label>
                <select name="sortOrder" class="sort-select">
                    <option value="">-- Select --</option>
                    <option value="ascending">Ascending</option>
                    <option value="descending">Descending</option>
                </select>

                <button type="submit" class="apply-button">APPLY</button>
            </form>
        </div>
    </div>
    </div>
    
    <script>
        document.querySelectorAll(".buy-btn").forEach(button => {
            button.addEventListener("click", function () {
                const row = this.closest("tr");
                const qtyInput = row.querySelector(".qty-input");
                const hiddenQty = row.querySelector(".qty-hidden");

                hiddenQty.value = qtyInput.value;
            });
        });
    </script>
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