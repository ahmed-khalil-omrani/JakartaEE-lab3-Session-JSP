package org.sid.lab_3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name="InfoServlet" , value="/details")
public class InfoServlet extends HttpServlet {
    @Override
    public void init(){}
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException {
        HttpSession session=req.getSession(false);
        res.setContentType("text/html");
        PrintWriter out=res.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Info Details</title>");
        // Bootstrap CSS
        out.println("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\" rel=\"stylesheet\">");
        out.println("</head>");
        // Body with Bootstrap background
        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>"); // Bootstrap container
        out.println("<div class='row justify-content-center'>");
        out.println("<div class='col-md-8'>");

        if(session==null){
            // Card for not logged in message
            out.println("<div class='card text-center shadow'>");
            out.println("<div class='card-body'>");
            out.println("<h3 class='card-title text-danger'>You must log in to view this information</h3>");
            out.println("<a href='./Login.jsp' class='btn btn-primary m-2'>Go to Login</a>");
            out.println("<a href='./index.jsp' class='btn btn-secondary m-2'>Return to Home</a>");
            out.println("</div></div>");
        }
        else{
            String sessionID=session.getId();
            Date systemDate=new Date();
            Date creationDate=new Date(session.getCreationTime());
            long elapsedSeconds=(System.currentTimeMillis()- session.getCreationTime())/1000;
            SimpleDateFormat sdf=new SimpleDateFormat("HH:mm:ss");

            String username=(String)session.getAttribute("username");

            // Card for session info
            out.println("<div class='card shadow'>");
            out.println("<div class='card-body'>");
            out.println("<h2 class='card-title mb-4'>Session Information</h2>");
            out.println("<p class='mb-2'><b>Session ID:</b> " + sessionID + "</p>");
            out.println("<p class='mb-2'><b>Username:</b> " + username + "</p>");
            out.println("<p class='mb-2'><b>System Date:</b> " + sdf.format(systemDate) + "</p>");
            out.println("<p class='mb-2'><b>Session Creation:</b> " + sdf.format(creationDate )+ "</p>");
            out.println("<p class='mb-2'><b>Time Elapsed:</b> " + elapsedSeconds + " seconds</p>");
            out.println("<a href='logout' class='btn btn-danger mt-3'>Logout</a>");
            out.println("</div></div>");
        }

        out.println("</div></div></div>"); // close container and rows

        // Bootstrap JS
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");
        out.println("</body></html>");
    }
}
