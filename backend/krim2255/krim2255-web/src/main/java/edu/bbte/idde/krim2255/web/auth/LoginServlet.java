package edu.bbte.idde.krim2255.web.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usernameParam = request.getParameter("username");
        String passwordParam = request.getParameter("password");

        String password = "password";
        String username = "admin";

        if (usernameParam.equals(username) && passwordParam.equals(password)) {
            request.getSession().setAttribute("username", username);
            log.info("User '{}' logged in successfully.", usernameParam);
            response.sendRedirect(request.getContextPath() + "/componentsTemplate");
        } else {
            log.warn("Failed login attempt for username: {}", usernameParam);
            response.sendRedirect(request.getContextPath() + "/login.html");
        }
    }
}
