<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>

    <title>FashionStore Products</title>

    <!-- COMMON CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- PRODUCT PAGE CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/product.css">

</head>

<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />

<!-- HERO SECTION -->
<div class="products-hero">

    <h1>Discover Fashion</h1>

    <p>
        Explore trending styles, premium collections,
        and modern fashion products.
    </p>

    <!-- SEARCH FORM -->
    <form action="${pageContext.request.contextPath}/products"
          method="get"
          class="hero-search">

        <input type="text"
               name="keyword"
               placeholder="Search for products, brands and more">

        <button type="submit">
            Search
        </button>

    </form>

</div>

<!-- MAIN CONTAINER -->
<div class="products-container">

    <!-- LEFT SIDEBAR FILTER -->
    <div class="filter-box">

        <h2>Filters</h2>

        <form action="${pageContext.request.contextPath}/products"
              method="get"
              class="filter-form">

            <!-- SEARCH -->
            <input type="text"
                   name="keyword"
                   placeholder="Search products">

            <!-- CATEGORY -->
            <select name="category">
                <option value="">All Categories</option>
                <option value="1">Men</option>
                <option value="2">Women</option>
                <option value="3">Kids</option>
                <option value="4">Footwear</option>
                <option value="5">Accessories</option>
            </select>

            <!-- PRICE -->
            <input type="number"
                   name="minPrice"
                   placeholder="Min Price">

            <input type="number"
                   name="maxPrice"
                   placeholder="Max Price">

            <!-- SORT -->
            <select name="sort">
                <option value="">Sort By</option>
                <option value="low">Price Low to High</option>
                <option value="high">Price High to Low</option>
            </select>

            <!-- BUTTON -->
            <button type="submit"
                    class="apply-btn">
                Apply Filter
            </button>

        </form>

    </div>

    <!-- PRODUCTS SECTION -->
    <div class="products-content">

        <div class="products-header">
            <h2>All Products</h2>
        </div>

        <!-- PRODUCT GRID -->
        <div class="product-grid">

            <c:forEach var="p" items="${products}">

                <a href="${pageContext.request.contextPath}/product-details?id=${p.productId}"
                   class="product-link">

                    <div class="product-card">

                        <img src="${pageContext.request.contextPath}/assets/images/${p.mainImage}"
                             alt="product">

                        <div class="product-info">

                            <h3>${p.productName}</h3>

                            <p>${p.brand}</p>

                            <!-- PRICE WITHOUT DECIMAL -->
                            <h4>₹<fmt:formatNumber value="${p.basePrice}" maxFractionDigits="0"/></h4>

                            <button>
                                Add To Cart
                            </button>

                        </div>

                    </div>

                </a>

            </c:forEach>

            <!-- NO PRODUCTS FOUND -->
            <c:if test="${empty products}">
                <div style="text-align:center; padding:50px; color:#888; width:100%;">
                    <h3>No products found!</h3>
                    <p>Try a different keyword.</p>
                </div>
            </c:if>

        </div>

    </div>

</div>

<!-- FOOTER -->
<jsp:include page="partials/footer.jsp" />

</body>
</html>