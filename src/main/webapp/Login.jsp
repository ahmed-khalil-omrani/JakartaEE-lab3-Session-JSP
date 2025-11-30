<%@ page session="false" contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center" style="height: 100vh;">
    <div class="col-md-4">

        <%
            HttpSession session = request.getSession(false);
            if (session != null) {
        %>

        <div class="alert alert-info text-center">
            🔐 You are already logged in.
        </div>

        <div class="text-center">
            <a href="index.jsp" class="btn btn-primary w-100">Return to Home</a>
        </div>

        <% } else { %>

        <div class="card shadow">
            <div class="card-body">
                <h3 class="text-center mb-4">Login</h3>

                <form action="verify" method="post">

                    <div class="mb-3">
                        <label class="form-label">Username</label>
                        <input type="text" name="username" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control" required>
                    </div>

                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-success w-100">Login</button>
                        <button type="reset" class="btn btn-secondary w-100">Reset</button>
                    </div>
                </form>

                <%
                    String loggedIn = request.getParameter("logedin");
                    if (loggedIn != null && "false".equals(loggedIn)) {
                %>
                <div class="alert alert-danger mt-3 text-center">
                    ❌ Invalid username or password!
                </div>
                <% } %>

            </div>
        </div>
        <% } %>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
