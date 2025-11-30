<%@ page session="false" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>

    <!-- Bootstrap CSS -->
    <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
            rel="stylesheet"
    >
</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow-sm">
        <div class="card-body text-center">

            <h1 class="mb-4">Hello World 👋</h1>

            <div class="d-flex justify-content-center gap-3">
                <%
                    HttpSession session = request.getSession(false);
                    if (session == null) {
                %>
                <a href="./Login.jsp" class="btn btn-primary">Login</a>
                <%
                    }
                %>

                <a href="details" class="btn btn-info text-white">Session Details</a>
            </div>

            <hr class="my-4">

            <%
                String action = request.getParameter("action");

                if ("logedIn".equals(action)) {
            %>
            <div class="alert alert-success mt-3">
                Authentication successful!
            </div>
            <%
            } else if ("logout".equals(action)) {
            %>
            <div class="alert alert-warning mt-3">
                 You have been disconnected.
            </div>
            <%
                }
            %>

        </div>
    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
