<%@ page import="com.fashionstore1.model.User" %>
<div class="navbar">

    <div class="logo">
        FashionStore
    </div>

    <div class="nav-links">

        <a href="${pageContext.request.contextPath}/home">Home</a>

        <a href="${pageContext.request.contextPath}/products">Products</a>

        <%
            User loggedUser = (User) session.getAttribute("loggedUser");

            if (loggedUser == null) {
        %>

            <a href="${pageContext.request.contextPath}/login">Login</a>

            <a href="${pageContext.request.contextPath}/register">Register</a>

        <%
            } else {
        %>

            <span class="welcome-user">
                Welcome, <%= loggedUser.getFullName() %>
            </span>

            <a href="${pageContext.request.contextPath}/cart?action=view">Cart</a>

            <a href="${pageContext.request.contextPath}/my-orders">My Orders</a>

            <a href="${pageContext.request.contextPath}/logout">Logout</a>

        <%
            }
        %>

    </div>

</div>
