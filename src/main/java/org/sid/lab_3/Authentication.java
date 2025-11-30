package org.sid.lab_3;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name="authentication", value="/verify")
public class Authentication extends HttpServlet  {
    @Override
    public void init(){}
public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException{
        String username= req.getParameter("username");
        String password=req.getParameter("password");
        System.out.println(username +" "+password);
        if("guest".equals(username)&&"horizon2024".equals(password)){
            HttpSession session=req.getSession(true);
            session.setAttribute("username",username);
            res.sendRedirect("index.jsp?action=logedIn");

        }else{
            System.out.println("false");
            res.sendRedirect("Login.jsp?logedin=false");
        }

}

}
