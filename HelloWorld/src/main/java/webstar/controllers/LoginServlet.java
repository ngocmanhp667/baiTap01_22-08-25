package webstar.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        // Kiểm tra login (tài khoản mẫu: trung / 123)
        if ("trung".equals(user) && "123".equals(pass)) {
            // Tạo cookie username
            Cookie cookie = new Cookie("username", user);
            cookie.setMaxAge(60); // sống 60 giây
            resp.addCookie(cookie);

            // Chuyển qua HelloServlet
            resp.sendRedirect("hello");
        } else {

            resp.sendRedirect("Login.html");
        }
    }
}
