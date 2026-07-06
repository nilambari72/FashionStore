<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Cart</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f5f5f5;
        }

        .cart-wrapper {
            width: 90%;
            margin: 30px auto;
        }

        .title {
            text-align: center;
            margin-bottom: 30px;
            color: #222;
            font-size: 32px;
        }

        .cart-container {
            display: flex;
            gap: 30px;
            align-items: flex-start;
        }

        .cart-items {
            flex: 3;
            display: flex;
            flex-direction: column;
            gap: 20px;
        }

        .cart-card {
            display: flex;
            background: white;
            border-radius: 12px;
            padding: 20px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            gap: 20px;
            transition: 0.3s;
        }

        .cart-card:hover {
            transform: translateY(-3px);
        }

        .product-img {
            width: 180px;
            height: 220px;
            object-fit: cover;
            border-radius: 10px;
        }

        .details {
            flex: 1;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .details h3 {
            font-size: 24px;
            color: #222;
            margin-bottom: 10px;
        }

        .details p {
            margin: 8px 0;
            color: #555;
            font-size: 16px;
        }

        .price {
            color: #ff3f6c;
            font-size: 22px;
            font-weight: bold;
        }

        .qty {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-top: 15px;
        }

        .qty button {
            width: 35px;
            height: 35px;
            border: none;
            background: #111;
            color: white;
            font-size: 18px;
            border-radius: 5px;
            cursor: pointer;
        }

        .qty button:hover {
            background: #444;
        }

        .qty span {
            font-size: 18px;
            font-weight: bold;
        }

        .actions {
            margin-top: 20px;
            display: flex;
            gap: 15px;
        }

        .actions button {
            padding: 12px 20px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 15px;
            font-weight: bold;
        }

        .remove {
            background: #dc3545;
            color: white;
        }

        .remove:hover {
            background: #b02a37;
        }

        .buy {
            background: #ff3f6c;
            color: white;
        }

        .buy:hover {
            background: #e7335f;
        }

        .summary {
            flex: 1;
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            position: sticky;
            top: 20px;
        }

        .summary h3 {
            margin-bottom: 15px;
            color: #222;
            font-size: 24px;
        }

        .summary p {
            margin: 15px 0;
            font-size: 17px;
            color: #444;
        }

        .summary h2 {
            margin: 20px 0;
            color: #ff3f6c;
        }

        .checkout {
            width: 100%;
            padding: 15px;
            border: none;
            border-radius: 8px;
            background: #ff3f6c;
            color: white;
            font-size: 18px;
            font-weight: bold;
            cursor: pointer;
        }

        .checkout:hover {
            background: #e7335f;
        }

        .empty-cart {
            text-align: center;
            padding: 50px;
            color: #888;
        }

        .empty-cart h3 {
            font-size: 24px;
            margin-bottom: 10px;
        }

        @media(max-width: 900px) {

            .cart-container {
                flex-direction: column;
            }

            .cart-card {
                flex-direction: column;
                align-items: center;
                text-align: center;
            }

            .product-img {
                width: 100%;
                max-width: 250px;
            }

            .actions {
                justify-content: center;
                flex-wrap: wrap;
            }

            .summary {
                width: 100%;
            }
        }

    </style>
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <div class="cart-wrapper">

        <h2 class="title">🛒 Your Cart</h2>

        <div class="cart-container">

            <div class="cart-items">

                <c:choose>

                    <c:when test="${empty cartItems}">
                        <div class="empty-cart">
                            <h3>Your cart is empty!</h3>
                            <p>Add some products to your cart.</p>
                            <br>
                            <a href="${pageContext.request.contextPath}/products"
                               style="background:#ff3f6c;
                                      color:white;
                                      padding:12px 24px;
                                      border-radius:8px;
                                      text-decoration:none;
                                      font-weight:bold;">
                                Shop Now
                            </a>
                        </div>
                    </c:when>

                    <c:otherwise>
                        <c:forEach var="item" items="${cartItems}">
                            <div class="cart-card">

                                <img class="product-img"
                                     src="${pageContext.request.contextPath}/assets/images/${item.productImage}"
                                     alt="product">

                                <div class="details">

                                    <h3>${item.productName}</h3>

                                    <p>Size: <b>${item.size}</b></p>

                                    <p class="price">
                                        ₹<fmt:formatNumber value="${item.price}" maxFractionDigits="0"/>
                                    </p>

                                    <div class="qty">

                                        <a href="${pageContext.request.contextPath}/cart?action=dec&variantId=${item.variantId}">
                                            <button>-</button>
                                        </a>

                                        <span>${item.quantity}</span>

                                        <a href="${pageContext.request.contextPath}/cart?action=inc&variantId=${item.variantId}">
                                            <button>+</button>
                                        </a>

                                    </div>

                                    <div class="actions">

                                        <a href="${pageContext.request.contextPath}/cart?action=remove&variantId=${item.variantId}">
                                            <button class="remove">Remove</button>
                                        </a>

                                        <a href="${pageContext.request.contextPath}/checkout?variantId=${item.variantId}">
                                            <button class="buy">Buy Now</button>
                                        </a>

                                    </div>

                                </div>

                            </div>
                        </c:forEach>
                    </c:otherwise>

                </c:choose>

            </div>

            <div class="summary">

                <h3>Price Details</h3>

                <hr>

                <c:set var="total" value="0"/>

                <c:forEach var="i" items="${cartItems}">
                    <c:set var="total" value="${total + i.price * i.quantity}"/>
                </c:forEach>

                <p>Total Items: ${cartItems.size()}</p>

                <h2>
                    Total: ₹<fmt:formatNumber value="${total}" maxFractionDigits="0"/>
                </h2>

                <a href="${pageContext.request.contextPath}/order">
                    <button class="checkout">Proceed to Buy</button>
                </a>

            </div>

        </div>

    </div>

    <footer style="background: black;
                   color: white;
                   text-align: center;
                   padding: 20px;
                   margin-top: 50px;">
        <p>© 2026 FashionStore. All Rights Reserved.</p>
    </footer>

</body>
</html>