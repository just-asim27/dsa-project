<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <title>Dashboard</title>
    <link
      href="https://fonts.googleapis.com/css2?family=Baloo+2:wght@500;600;700&display=swap"
      rel="stylesheet"
    />
    <style>
      * {
        box-sizing: border-box;
        margin: 0;
        padding: 0;
        font-family: "Baloo 2", cursive;
      }
      body {
        min-height: 100vh;
        background: url("../images/dashboard-background.png") no-repeat center
          center fixed;
        background-size: cover;
        padding: 30px;
      }
      /* Revenue fixed in corner */
      .top-bar {
        position: fixed;
        top: 16px;
        right: 16px;
        z-index: 1000;
      }
      .revenue {
        background: #f6c98b;
        padding: 14px 28px;
        border-radius: 35px;
        font-weight: 700;
        font-size: 18px;
        color: #7a3e00;
        box-shadow: 0 6px 15px rgba(0, 0, 0, 0.2);
      }
      /* Centered page content */
      .page {
        min-height: 100vh;
        display: flex;
        align-items: center;
        justify-content: center;
      }
      .cards {
        display: flex;
        justify-content: center;
        align-items: center;
        gap: 60px;
        max-width: 1200px;
        width: 100%;
      }
      /* Card */
      .card {
        position: relative;
        background: #6b3a00;
        width: 360px;
        height: 440px;
        border-radius: 10px;
        padding: 140px 20px 20px;
        display: flex;
        flex-direction: column;
        justify-content: center;
        text-align: center;
        color: #fff;
        box-shadow: 0 22px 45px rgba(0, 0, 0, 0.45);
        transition: transform 0.4s ease, box-shadow 0.4s ease;
        animation: floatIdle 5s ease-in-out infinite;
      }
      .card:hover {
        transform: translateY(-12px);
        box-shadow: 0 35px 60px rgba(0, 0, 0, 0.55);
      }
      /* Floating image */
      .card img {
        position: absolute;
        top: -80px;
        left: 50%;
        transform: translateX(-50%);
        width: 220px;
        height: 220px;
        object-fit: contain;
        background: #fff;
        padding: 12px;
        border: 3px solid #000;
        box-shadow: 0 18px 34px rgba(0, 0, 0, 0.5);
        animation: floatImg 4s ease-in-out infinite;
      }
      /* Centered title */
      .card h2 {
        margin: 0;
        font-size: 30px;
        letter-spacing: 1.5px;
        font-weight: 700;
        flex-grow: 1;
        display: flex;
        align-items: center;
        justify-content: center;
      }
      /* Floating button (half outside bottom) */
      .card button {
        position: absolute;
        bottom: -28px;
        left: 50%;
        transform: translateX(-50%);
        background: #f6c98b;
        border: 3px solid #000;
        padding: 16px 55px;
        border-radius: 50px;
        font-size: 22px;
        font-weight: 700;
        cursor: pointer;
        color: #000;
        box-shadow: 0 16px 32px rgba(0, 0, 0, 0.45);
        transition: all 0.35s ease;
        animation: floatBtn 3.5s ease-in-out infinite;
      }
      .card button:hover {
        background: #ffdfb8;
        transform: translateX(-50%) translateY(-6px) scale(1.05);
        box-shadow: 0 22px 40px rgba(0, 0, 0, 0.55);
      }
      /* Animations */
      @keyframes floatIdle {
        0% {
          transform: translateY(0);
        }
        50% {
          transform: translateY(-8px);
        }
        100% {
          transform: translateY(0);
        }
      }
      @keyframes floatImg {
        0% {
          transform: translateX(-50%) translateY(0);
        }
        50% {
          transform: translateX(-50%) translateY(-10px);
        }
        100% {
          transform: translateX(-50%) translateY(0);
        }
      }
      @keyframes floatBtn {
        0% {
          transform: translateX(-50%) translateY(0);
        }
        50% {
          transform: translateX(-50%) translateY(-6px);
        }
        100% {
          transform: translateX(-50%) translateY(0);
        }
      }
      @media (max-width: 900px) {
        .cards {
          flex-direction: column;
          gap: 40px;
        }
      }
    </style>
  </head>
  <body>
    <div class="top-bar">
      <div class="revenue">📈 Revenue: Rs.1500</div>
    </div>

    <div class="page">
      <div class="cards">
        <div class="card">
          <img src="../images/inventory.jpg" alt="Inventory" />
          <h2>INVENTORY</h2>
          <button>View</button>
        </div>
        <div class="card">
          <img src="../images/production-area.jpg" alt="Production Area" />
          <h2>PRODUCTION AREA</h2>
          <button>Go</button>
        </div>
        <div class="card">
          <img src="../images/bakery-shop.jpeg" alt="Bakery Shop" />
          <h2>BAKERY SHOP</h2>
          <button>View</button>
        </div>
      </div>
    </div>
  </body>
</html>