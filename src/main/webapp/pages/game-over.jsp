<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Game Over</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Arial Black', Arial, sans-serif;
            background: url('<%= request.getContextPath() %>/images/dashboard-background.jpeg')
                        center / cover no-repeat;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .game-over-card {
            background-color: #6d4423;
            border-radius: 30px;
            padding: 40px 50px;
            max-width: 500px;
            text-align: center;
            box-shadow: 0 10px 20px rgba(0,0,0,0.45);
            animation: fadeIn 0.6s ease;
        }

        .title {
            font-size: 48px;
            color: #f5e6d3;
            margin-bottom: 20px;
            text-transform: uppercase;
            letter-spacing: 2px;
        }

        .subtitle {
            font-size: 20px;
            color: #e5d6c3;
            margin-bottom: 35px;
            line-height: 1.5;
        }

        .btn {
    			display: inline-block;
    			background-color: #f5e6d3;
    			color: #6d4423;
    			padding: 14px 45px;
    			border-radius: 50px;
    			font-size: 20px;
    			font-weight: bold;
    			text-decoration: none;
    			transition: all 0.3s ease;
    			box-shadow: 0 6px 12px rgba(0,0,0,0.35);

    			border: none;
    			outline: none;
    			cursor: pointer;
    			appearance: none;
    			-webkit-appearance: none;
		}

        .btn:hover {
            background-color: #e5d6c3;
            transform: translateY(-2px);
        }

        .btn:active {
            transform: translateY(0);
            box-shadow: 0 3px 6px rgba(0,0,0,0.3);
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(15px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
    </style>
</head>

<body>

    <div class="game-over-card">
        <div class="title">Game Over</div>

        <div class="subtitle">
            Your bakery has gone bankrupt.<br>
            The ovens are cold, the shelves are empty.<br><br>
            But every great baker starts again.
        </div>

        <form action="<%= request.getContextPath() %>/GameResetController" method="post">
    			<button type="submit" class="btn">Start Again</button>
		</form>
    </div>

</body>
</html>
