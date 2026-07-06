<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Checkout - FashionStore</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body style="margin:0;padding:0;background:#f5f5f5;font-family:Arial,sans-serif;">

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />

<!-- CHECKOUT CONTAINER -->
<div style="width:55%;margin:40px auto;background:white;padding:40px;border-radius:15px;box-shadow:0 2px 15px rgba(0,0,0,0.1);">

    <!-- ORDER SUMMARY -->
    <c:if test="${variant != null}">
        <div style="background:#fff5f7;border:1.5px solid #ffd6e0;border-radius:12px;padding:20px;margin-bottom:25px;">

            <h3 style="font-size:18px;color:#ff3f6c;margin-bottom:15px;">
                📦 Order Summary
            </h3>

            <div style="display:flex;justify-content:space-between;padding:10px 0;border-bottom:1px solid #ffd6e0;">
                <span style="color:#666;font-size:15px;">Product</span>
                <span style="font-weight:bold;color:#222;font-size:15px;">${variant.productName}</span>
            </div>

            <div style="display:flex;justify-content:space-between;padding:10px 0;border-bottom:1px solid #ffd6e0;">
                <span style="color:#666;font-size:15px;">Size</span>
                <span style="font-weight:bold;color:#222;font-size:15px;">${variant.size}</span>
            </div>

            <div style="display:flex;justify-content:space-between;padding:10px 0;">
                <span style="color:#666;font-size:15px;">Price</span>
                <!-- PRICE WITHOUT DECIMAL -->
                <span style="font-weight:bold;color:#ff3f6c;font-size:18px;">
                    ₹<fmt:formatNumber value="${variant.variantPrice}" maxFractionDigits="0"/>
                </span>
            </div>

        </div>
    </c:if>

    <!-- ADDRESS FORM -->
    <form action="${pageContext.request.contextPath}/order" method="post">

        <input type="hidden" name="variantId" value="${param.variantId}">

        <!-- SHIPPING ADDRESS -->
        <h3 style="font-size:17px;color:#333;margin-bottom:15px;margin-top:5px;">
            📍 Shipping Address
        </h3>

        <input type="text"
               name="name"
               placeholder="👤 Full Name"
               required
               style="width:100%;padding:14px 16px;margin-bottom:15px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;font-family:Arial,sans-serif;">

        <input type="text"
               name="phone"
               placeholder="📱 Phone Number"
               required
               style="width:100%;padding:14px 16px;margin-bottom:15px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;font-family:Arial,sans-serif;">

        <textarea name="address"
                  placeholder="🏠 Full Address"
                  required
                  style="width:100%;padding:14px 16px;margin-bottom:15px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;height:100px;resize:none;font-family:Arial,sans-serif;"></textarea>

        <input type="text"
               name="city"
               placeholder="🏙️ City"
               required
               style="width:100%;padding:14px 16px;margin-bottom:15px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;font-family:Arial,sans-serif;">

        <input type="text"
               name="pincode"
               placeholder="📮 Pincode"
               required
               style="width:100%;padding:14px 16px;margin-bottom:20px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;font-family:Arial,sans-serif;">

        <!-- PAYMENT METHOD -->
        <h3 style="font-size:17px;color:#333;margin-bottom:15px;">
            💳 Payment Method
        </h3>

        <select name="payment"
                required
                style="width:100%;padding:14px 16px;margin-bottom:25px;border:1.5px solid #ffd6e0;border-radius:10px;font-size:15px;background:#fff5f7;outline:none;font-family:Arial,sans-serif;">
            <option value="">Select Payment Method</option>
            <option value="COD">💵 Cash On Delivery</option>
            <option value="CARD">💳 Card</option>
            <option value="UPI">📲 UPI</option>
        </select>

        <!-- PLACE ORDER BUTTON -->
        <button type="submit"
                style="width:100%;padding:16px;background:#ff3f6c;color:white;border:none;border-radius:10px;font-size:18px;font-weight:bold;cursor:pointer;margin-bottom:12px;">
            🛒 Place Order
        </button>

        <!-- GO TO CART BUTTON -->
        <a href="${pageContext.request.contextPath}/cart?action=view"
           style="text-decoration:none;">
            <button type="button"
                    style="width:100%;padding:14px;background:white;color:#ff3f6c;border:2px solid #ff3f6c;border-radius:10px;font-size:16px;font-weight:bold;cursor:pointer;">
                ← Go To Cart
            </button>
        </a>

    </form>

</div>

<!-- FOOTER -->
<jsp:include page="partials/footer.jsp" />

</body>
</html>