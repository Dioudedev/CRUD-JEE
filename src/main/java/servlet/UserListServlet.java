package servlet;

import dao.UserDAO;
import dao.UserDAOJPA;   // ou UserDAOJDBC
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.User;
import java.io.IOException;
import java.util.List;

@WebServlet("/list")
public class UserListServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOJPA(); // ← changez ici pour JDBC ou JPA

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<User> users = userDAO.getAllUsers();
        req.setAttribute("users", users);
        req.getRequestDispatcher("/views/list.jsp").forward(req, resp);
    }
}
