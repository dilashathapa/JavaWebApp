package learninglog.user.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import learninglog.user.model.User;
import learninglog.user.model.dao.UserDAO;

import java.io.IOException;
@WebServlet("/user")
public class UserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        UserDAO userDAO = new UserDAO();
        String action = request.getParameter("action");

        if (action.equals("register")) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String role = request.getParameter("role");

            User user = new User(name, email, password, role);
            userDAO.registerUser(user);
            response.sendRedirect("views/login.jsp");
        } else if (action.equals("login")) {
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            User user = userDAO.loginUser(email,password);
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                if (user.getRole().equals("ADMIN")) {
                    response.sendRedirect("views/admin.jsp");
                } else {
                    response.sendRedirect("views/dashboard.jsp");
                }
            }

        } else if (action.equals("logout")) {
            HttpSession session = request.getSession();
            session.invalidate();
            response.sendRedirect("views/login.jsp");
        }
    }
}
