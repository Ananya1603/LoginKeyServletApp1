package com1.example;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String firstname = "";
        String dob = "";

        if (username.equals("ravi") && password.equals("1234")) {
            firstname = "ravi";
            dob = "10052010";
        } 
        else if (username.equals("amit") && password.equals("abcd")) {
            firstname = "amit";
            dob = "15082009";
        } 
        else {
            out.println("<h2>Invalid username or password</h2>");
            out.println("<a href='index.html'>Try Again</a>");
            return;
        }

        String key = firstname.substring(0, 2) + dob;

        out.println("<html><body>");
        out.println("<h2>Login Successful</h2>");
        out.println("<p>Name: " + firstname + "</p>");
        out.println("<p>Key: " + key + "</p>");
        out.println("</body></html>");
    }
}