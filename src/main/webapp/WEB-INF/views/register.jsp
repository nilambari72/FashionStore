<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Register</title>

    <!-- COMMON CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- REGISTER CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>

<body>

<!-- NAVBAR -->
<jsp:include page="partials/navbar.jsp" />



<!-- REGISTER CONTAINER -->
<div class="auth-container">

    <div class="auth-box">

        <h1>Create Account</h1>

        <p>
            Join FashionStore and explore
            modern fashion collections.
        </p>



        <!-- ERROR MESSAGE -->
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



        <!-- REGISTER FORM -->
        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <input type="text"
                   name="fullName"
                   placeholder="Full Name"
                   required>

            <input type="email"
                   name="email"
                   placeholder="Email Address"
                   required>

            <input type="text"
                   name="phone"
                   placeholder="Phone Number"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Password"
                   required>

            <input type="password"
                   name="confirmPassword"
                   placeholder="Confirm Password"
                   required>

            <button type="submit">

                Register

            </button>

        </form>



        <!-- LOGIN LINK -->
        <div class="auth-link">

            Already have an account?

            <a href="${pageContext.request.contextPath}/login">

                Login

            </a>

        </div>

    </div>

</div>

</body>
</html>