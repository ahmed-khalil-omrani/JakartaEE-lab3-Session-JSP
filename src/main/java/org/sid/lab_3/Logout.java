package org.sid.lab_3;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "logoutServlet", value = "/logout")
public class Logout extends HttpServlet {


    public void init() {
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        HttpSession session=request.getSession(false);
        session.invalidate();
        response.sendRedirect("index.jsp?action=logout");

    }

}