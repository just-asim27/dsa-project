<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <title>Bake and Sell Tycoon</title>

    <link
      href="https://fonts.googleapis.com/css2?family=Baloo+2:wght@600;700;800&display=swap"
      rel="stylesheet"
    />

    <style>
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Baloo 2", cursive;
      }

      html,
      body {
        width: 100%;
        height: 100%;
        overflow: hidden;
      }

      /* ================= HERO ================= */
      .hero {
        width: 100vw;
        height: 100vh;
        position: relative;
        overflow: hidden;
      }

      /* Background Image */
      .hero img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        animation: breath 14s ease-in-out infinite;
      }

      /* Dotted Overlay */
      .hero::before {
        content: "";
        position: absolute;
        inset: 0;
        background: radial-gradient(
          rgba(255, 255, 255, 0.22) 1px,
          transparent 1px
        );
        background-size: 20px 20px;
        opacity: 0.35;
        pointer-events: none;
        z-index: 1;
      }

      /* Light Sweep Effect */
      .hero::after {
        content: "";
        position: absolute;
        inset: -100%;
        background: linear-gradient(
          120deg,
          transparent 40%,
          rgba(255, 255, 255, 0.12) 50%,
          transparent 60%
        );
        animation: lightSweep 8s linear infinite;
        pointer-events: none;
        z-index: 1;
      }

      /* ================= CIRCULAR PLAY BUTTON ================= */
      .play-circle {
        position: absolute;
        top: 60%;
        left: 50%;
        transform: translate(-50%, -50%);
        width: 110px;
        height: 110px;
        background: #9c5b1a;
        border-radius: 50%; /* PERFECT CIRCLE */
        display: flex;
        align-items: center;
        justify-content: center;
        cursor: pointer;

        /* GLOW */
        box-shadow: 0 0 18px rgba(255, 190, 120, 0.6),
          0 0 40px rgba(255, 170, 80, 0.45), 0 0 80px rgba(255, 140, 40, 0.3);

        animation: glowPulse 2.2s infinite;
        transition: 0.3s;
        z-index: 3;
      }

      /* Triangle Icon */
      .play-triangle {
        width: 0;
        height: 0;
        border-left: 32px solid #fff;
        border-top: 20px solid transparent;
        border-bottom: 20px solid transparent;
        margin-left: 6px;
      }

      /* Hover */
      .play-circle:hover {
        transform: translate(-50%, -50%) scale(1.15);
        box-shadow: 0 0 30px rgba(255, 200, 140, 0.8),
          0 0 65px rgba(255, 170, 80, 0.6), 0 0 110px rgba(255, 140, 40, 0.5);
      }

      /* ================= ANIMATIONS ================= */
      @keyframes glowPulse {
        0% {
          box-shadow: 0 0 15px rgba(255, 190, 120, 0.5),
            0 0 35px rgba(255, 170, 80, 0.35), 0 0 60px rgba(255, 140, 40, 0.25);
        }
        50% {
          box-shadow: 0 0 30px rgba(255, 200, 140, 0.8),
            0 0 70px rgba(255, 170, 80, 0.6), 0 0 120px rgba(255, 140, 40, 0.5);
        }
        100% {
          box-shadow: 0 0 15px rgba(255, 190, 120, 0.5),
            0 0 35px rgba(255, 170, 80, 0.35), 0 0 60px rgba(255, 140, 40, 0.25);
        }
      }

      @keyframes breath {
        0% {
          transform: scale(1);
        }
        50% {
          transform: scale(1.06);
        }
        100% {
          transform: scale(1);
        }
      }

      @keyframes lightSweep {
        from {
          transform: translate(-30%, -30%);
        }
        to {
          transform: translate(30%, 30%);
        }
      }
    </style>
  </head>

  <body>
    <div class="hero">
      <img src="images/index-background.png" alt="Bake and Sell Tycoon" />

      <!-- CIRCLE PLAY BUTTON -->
      <div class="play-circle" onclick="location.href='pages/dashboard.jsp'">
        <div class="play-triangle"></div>
      </div>
    </div>
  </body>
</html>