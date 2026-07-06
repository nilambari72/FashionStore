<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/product-details.css">
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />

<!-- PRODUCT DETAILS -->
<div class="details-container">

    <!-- IMAGE -->
    <div class="details-image">
        <img src="${pageContext.request.contextPath}/assets/images/${product.mainImage}"
             alt="product">
    </div>

    <!-- CONTENT -->
    <div class="details-content">

        <h1>${product.productName}</h1>

        <h3 class="brand">${product.brand}</h3>

        <!-- PRICE WITHOUT DECIMAL -->
        <h2 class="price">
            ₹<fmt:formatNumber value="${product.basePrice}" maxFractionDigits="0"/>
        </h2>

        <p class="desc">${product.description}</p>

        <!-- SIZE FORM -->
        <form action="cart" method="get">

            <input type="hidden" name="action" value="add">

            <h3 class="size-title">Select Size</h3>

            <div class="sizes">
                <c:forEach var="v" items="${variants}">
                    <label class="size-box">
                        <input type="radio"
                               name="variantId"
                               value="${v.variantId}"
                               required>
                        <span>${v.size}</span>
                    </label>
                </c:forEach>
            </div>

            <!-- ADD TO CART BUTTON -->
            <button type="submit" class="cart-btn">
                Add To Cart
            </button>

        </form>

        <!-- BUY NOW BUTTON -->
        <button type="button"
                onclick="buyNow()"
                style="width:300px;
                       padding:16px;
                       border:none;
                       border-radius:8px;
                       background:#ff3f6c;
                       color:white;
                       font-size:20px;
                       font-weight:bold;
                       cursor:pointer;
                       margin-top:15px;
                       display:block;">
            Buy Now
        </button>

    </div>

</div>

<script>
function buyNow() {
    var selected = document.querySelector('input[name=variantId]:checked');
    if (!selected) {
        alert('Please select a size first!');
        return;
    }
    window.location.href = '${pageContext.request.contextPath}/checkout?variantId=' + selected.value;
}
</script>

<!-- FOOTER -->
<jsp:include page="partials/footer.jsp" />

</body>
</html>