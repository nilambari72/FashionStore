<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>FashionStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/home.css">
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar">
    <div class="logo">FashionStore</div>
    <ul class="nav-links">
        <li><a href="home">Home</a></li>
        <li><a href="products">Products</a></li>
        <c:choose>
            <c:when test="${not empty loggedUser}">
                <li><a href="cart?action=view">Cart</a></li>
                <li><a href="my-orders">My Orders</a></li>
                <li><a href="logout">Logout</a></li>
            </c:when>
            <c:otherwise>
                <li><a href="login">Login</a></li>
                <li><a href="register">Register</a></li>
            </c:otherwise>
        </c:choose>
    </ul>
</nav>

<!-- HERO SECTION -->
<section class="hero"
style="
background:
linear-gradient(rgba(0,0,0,0.3), rgba(0,0,0,0.3)),
url('${pageContext.request.contextPath}/assets/images/image.png');
background-size:cover;
background-position:center;
background-repeat:no-repeat;
">
    <div class="hero-content">
        <h1 style="color:white; text-shadow:2px 2px 8px rgba(0,0,0,0.8);">
            Welcome To FashionStore
        </h1>
        <p style="color:white; text-shadow:1px 1px 6px rgba(0,0,0,0.8);">
            Discover trendy fashion collections for men, women and kids.
        </p>
        <a href="products" class="shop-btn">Shop Now</a>
    </div>
</section>

<!-- PRODUCTS -->
<section class="products-section">
    <h2 class="section-title">Trending Products</h2>
    <div class="product-grid">
        <c:forEach var="p" items="${products}">
            <div class="product-card">
                <img src="${pageContext.request.contextPath}/assets/images/${p.mainImage}" alt="product">
                <div class="product-content">
                    <h3>${p.productName}</h3>
                    <p class="brand">${p.brand}</p>
                    <p class="price">₹<fmt:formatNumber value="${p.basePrice}" maxFractionDigits="0"/></p>
                    <div class="btn-group">
                        <a href="product-details?id=${p.productId}" class="details-btn">View Details</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</section>

<!-- FOOTER -->
<footer class="footer">
    <p>© 2026 FashionStore. All Rights Reserved.</p>
</footer>

</body>
</html>
