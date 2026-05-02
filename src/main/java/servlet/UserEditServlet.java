package servlet;

import dao.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.User;
import java.io.IOException;

@WebServlet("/edit")
public class UserEditServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOJPA();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        User user = userDAO.getUserById(id);
        req.setAttribute("user", user);
        req.getRequestDispatcher("/views/edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int    id      = Integer.parseInt(req.getParameter("id"));
        String name    = req.getParameter("name");
        String email   = req.getParameter("email");
        String country = req.getParameter("country");

        User user = new User(name, email, country);
        user.setId(id);
        userDAO.updateUser(user);
        resp.sendRedirect("list");
    }
}
