package com.ngg;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class HelloServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h1>Bonjour depuis NggApp sur Tomcat !</h1>");
        out.println("<p>Pipeline DevOps fonctionnel ✅</p>");
    }
}
