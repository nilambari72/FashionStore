<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Placed!</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        body { background:#f5f5f5; font-family:Arial,sans-serif; }
        .success-container {
            width: 50%;
            margin: 80px auto;
            background: white;
            padding: 50px;
            border-radius: 15px;
            box-shadow: 0 2px 15px rgba(0,0,0,0.1);
            text-align: center;
        }
        .tick { font-size: 80px; margin-bottom: 20px; }
        h2 { font-size: 28px; color: #222; margin-bottom: 15px; }
        p { font-size: 16px; color: #666; margin-bottom: 30px; }
        .orders-btn {
            display: inline-block;
            padding: 14px 30px;
            background: #ff3f6c;
            color: white;
            border-radius: 10px;
            text-decoration: none;
            font-size: 16px;
            font-weight: bold;
            margin: 10px;
        }
        .home-btn {
            display: inline-block;
            padding: 14px 30px;
            background: white;
            color: #ff3f6c;
            border-radius: 10px;
            text-decoration: none;
            font-size: 16px;
            font-weight: bold;
            border: 2px solid #ff3f6c;
            margin: 10px;
        }
    </style>
</head>
<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />

<div class="success-container">

    <!-- TICK MARK -->
    <div class="tick">&#127881;</div>

    <!-- SUCCESS MESSAGE -->
    <h2>Order Placed Successfully!</h2>

    <p>Thank you for shopping with FashionStore! <br>
    Your order has been placed and will be delivered soon.</p>

    <!-- BUTTONS -->
    <a href="${pageContext.request.contextPath}/my-orders" class="orders-btn">
        View My Orders
    </a>

    <a href="${pageContext.request.contextPath}/home" class="home-btn">
        Continue Shopping
    </a>

</div>

<!-- FOOTER -->
<footer style="background:black;color:white;text-align:center;padding:20px;margin-top:50px;">
    <p>© 2026 FashionStore. All Rights Reserved.</p>
</footer>

</body>
</html>