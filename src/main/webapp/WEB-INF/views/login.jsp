<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Login</title>

    <!-- COMMON CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- AUTH CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>

<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />



<!-- LOGIN CONTAINER -->
<div class="auth-container">

    <div class="auth-box">

        <h1>Welcome Back</h1>

        <p>
            Login to continue shopping
            with FashionStore.
        </p>



        <!-- ERROR -->
        <%
            String error =
                    (String)request.getAttribute("error");

            if(error != null){
        %>

            <div class="error-msg">
                <%= error %>
            </div>

        <%
            }
        %>



        <!-- LOGIN FORM -->
        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <input type="email"
                   name="email"
                   placeholder="Email Address"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Password"
                   required>

            <button type="submit">

                Login

            </button>

        </form>



        <!-- REGISTER LINK -->
        <div class="auth-link">

            Don't have an account?

            <a href="${pageContext.request.contextPath}/register">

                Register

            </a>

        </div>

    </div>

</div>

</body>
</html>