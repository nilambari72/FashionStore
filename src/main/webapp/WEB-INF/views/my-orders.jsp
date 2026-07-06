<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Orders</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        * { margin:0; padding:0; box-sizing:border-box; font-family:Arial,sans-serif; }
        body { background:#f5f5f5; 
        }
        .orders-container {
         width:70%; margin:40px auto; 
         }
        .orders-container h2 {
        
         font-size:28px; color:#222; margin-bottom:25px; border-bottom:2px solid #ff3f6c; padding-bottom:10px;
          }
        .order-card {
         background:white; border-radius:12px; padding:25px; margin-bottom:20px; box-shadow:0 2px 10px rgba(0,0,0,0.08); 
         }
        .order-top {
         display:flex; justify-content:space-between; align-items:center; margin-bottom:15px; 
         }
        .order-top h3 {
         font-size:20px; color:#222; 
         }
        .status {
         background:#fff5f7; color:#ff3f6c; padding:6px 14px; border-radius:20px; font-size:14px; font-weight:bold; border:1px solid #ffd6e0; }
        .order-card p {
         font-size:15px; color:#555; margin-bottom:10px;
         }
        .order-card p span {
         font-weight:bold; color:#222; 
         }
        .view-btn { 
        display:inline-block; margin-top:10px; padding:10px 20px; background:#ff3f6c; color:white; border-radius:8px; text-decoration:none; font-weight:bold; font-size:14px; }
        .view-btn:hover { background:#e7335f;
         }
        .no-orders {
         text-align:center; padding:50px; color:#888; 
         }
        .no-orders h3 { 
        font-size:24px; margin-bottom:10px; 
        }
    </style>
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />

<!-- ORDERS CONTAINER -->
<div class="orders-container">

    <h2>My Orders</h2>

    <!-- NO ORDERS MESSAGE -->
    <c:if test="${empty orders}">
        <div class="no-orders">
            <h3>No orders found!</h3>
            <p>You have not placed any orders yet.</p>
            <br>
            <a href="${pageContext.request.contextPath}/products"
               style="background:#ff3f6c;color:white;padding:12px 24px;border-radius:8px;text-decoration:none;font-weight:bold;">
                Shop Now
            </a>
        </div>
    </c:if>

    <!-- ORDERS LIST -->
    <c:forEach var="o" items="${orders}">

        <div class="order-card">

            <!-- ORDER TOP -->
            <div class="order-top">
                <h3>Order #${o.orderId}</h3>
                <span class="status">Placed</span>
            </div>

            <!-- TOTAL AMOUNT -->
            <p>Total: <span>₹<fmt:formatNumber value="${o.totalAmount}" maxFractionDigits="0"/></span></p>

            <!-- PAYMENT METHOD -->
            <p>Payment: <span>${o.paymentMethod}</span></p>

            <!-- ORDER DATE -->
            <p>Date: <span>${o.orderDate}</span></p>

            <!-- ADDRESS -->
            <p>Address: <span>${o.name}, ${o.city}, ${o.pincode}</span></p>

            <!-- VIEW DETAILS BUTTON -->
            <a href="${pageContext.request.contextPath}/order-details?orderId=${o.orderId}"
               class="view-btn">
                View Details
            </a>

        </div>

    </c:forEach>

</div>

<!-- FOOTER -->
<footer style="background:black;color:white;text-align:center;padding:20px;margin-top:50px;">
    <p>© 2026 FashionStore. All Rights Reserved.</p>
</footer>

</body>
</html>