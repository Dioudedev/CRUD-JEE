package servlet;

import dao.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.User;
import java.io.IOException;

@WebServlet("/add")
public class UserAddServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOJPA();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name    = req.getParameter("name");
        String email   = req.getParameter("email");
        String country = req.getParameter("country");

        userDAO.addUser(new User(name, email, country));
        resp.sendRedirect("list");
    }
}
