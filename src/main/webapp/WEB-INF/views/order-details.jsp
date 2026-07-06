<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Details</title>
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

        /* MAIN CONTAINER */
        .details-container {
            width: 70%;
            margin: 40px auto;
        }

        /* PAGE TITLE */
        .details-container h2 {
            font-size: 28px;
            color: #222;
            margin-bottom: 25px;
            border-bottom: 2px solid #ff3f6c;
            padding-bottom: 10px;
        }

        /* ITEM CARD */
        .item-card {
            display: flex;
            gap: 20px;
            background: white;
            border-radius: 12px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }

        /* PRODUCT IMAGE */
        .item-card img {
            width: 150px;
            height: 180px;
            object-fit: cover;
            border-radius: 10px;
        }

        /* PRODUCT INFO */
        .info {
            flex: 1;
            display: flex;
            flex-direction: column;
            justify-content: center;
            gap: 10px;
        }

        .info h4 {
            font-size: 20px;
            color: #222;
        }

        .info p {
            font-size: 15px;
            color: #555;
        }

        .info p span {
            font-weight: bold;
            color: #222;
        }

        .info .price {
            font-size: 18px;
            font-weight: bold;
            color: #ff3f6c;
        }

        .info .total {
            font-size: 18px;
            font-weight: bold;
            color: #222;
        }

        /* BACK BUTTON */
        .back-btn {
            display: inline-block;
            margin-top: 20px;
            padding: 12px 24px;
            background: #ff3f6c;
            color: white;
            border-radius: 8px;
            text-decoration: none;
            font-weight: bold;
            font-size: 14px;
        }

        .back-btn:hover {
            background: #e7335f;
        }

        /* RESPONSIVE */
        @media(max-width: 768px) {
            .details-container {
                width: 90%;
            }
            .item-card {
                flex-direction: column;
            }
            .item-card img {
                width: 100%;
                max-width: 250px;
            }
        }

    </style>
</head>

<body>

    <!-- NAVBAR -->
    <jsp:include page="partials/navbar.jsp" />

    <!-- DETAILS CONTAINER -->
    <div class="details-container">

        <h2>Order Details</h2>

        <c:forEach var="i" items="${items}">

            <div class="item-card">

                <!-- PRODUCT IMAGE -->
                <img src="${pageContext.request.contextPath}/assets/images/${i.productImage}"
                     alt="product">

                <!-- PRODUCT INFO -->
                <div class="info">

                    <h4>${i.productName}</h4>

                    <p>Size: <span>${i.size}</span></p>

                    <!-- PRICE WITHOUT DECIMAL -->
                    <p class="price">
                        ₹<fmt:formatNumber value="${i.price}" maxFractionDigits="0"/>
                    </p>

                    <p>Qty: <span>${i.quantity}</span></p>

                    <!-- TOTAL WITHOUT DECIMAL -->
                    <p class="total">
                        Total: ₹<fmt:formatNumber value="${i.price * i.quantity}" maxFractionDigits="0"/>
                    </p>

                </div>

            </div>

        </c:forEach>

        <!-- BACK BUTTON -->
        <a href="${pageContext.request.contextPath}/my-orders"
           class="back-btn">
            ← Back To My Orders
        </a>

    </div>

    <!-- FOOTER -->
    <footer style="background:black;
                   color:white;
                   text-align:center;
                   padding:20px;
                   margin-top:50px;">
        <p>© 2026 FashionStore. All Rights Reserved.</p>
    </footer>

</body>
</html>