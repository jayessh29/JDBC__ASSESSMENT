package connecter;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dbconnection.UserDAO;
import model.User;

/**
 * Servlet implementation class UserController
 */
@WebServlet("/UserController")
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	   String action = request.getParameter("action");

           if ("INSERT".equals(action))
           {
               insertUser(request, response);
           }
           else if ("SEARCH".equals(action))
           
           {
               searchUser(request, response);
           } 
           
           else if ("UPDATE".equals(action)) 
           
           {
               updateUser(request, response);
           }
           
           else if ("DELETE".equals(action))
           
           {
               deleteUser(request, response);
           }
       }

       private void insertUser(HttpServletRequest request, HttpServletResponse response)
               throws IOException {
           User user = new User();
           user.setId(Integer.parseInt(request.getParameter("id")));
           user.setFirstName(request.getParameter("firstName"));
           user.setLastName(request.getParameter("lastName"));
           user.setEmail(request.getParameter("email"));
           user.setMobile(request.getParameter("mobile"));

           if (userDAO.insertUser(user)) {
               response.getWriter().println("User inserted successfully!");
           } else {
               response.getWriter().println("Insert failed!");
           }
       }

       private void searchUser(HttpServletRequest request, HttpServletResponse response)
               throws IOException {
           int id = Integer.parseInt(request.getParameter("id"));
           User user = userDAO.getUserById(id);

           if (user != null) {
               response.getWriter().println("User found: " + user.getFirstName() + " " + user.getLastName());
           } else {
               response.getWriter().println("User not found!");
           }
       }

       private void updateUser(HttpServletRequest request, HttpServletResponse response)
               throws IOException {
           User user = new User();
           user.setId(Integer.parseInt(request.getParameter("id")));
           user.setFirstName(request.getParameter("firstName"));
           user.setLastName(request.getParameter("lastName"));
           user.setEmail(request.getParameter("email"));
           user.setMobile(request.getParameter("mobile"));

           if (userDAO.updateUser(user)) {
               response.getWriter().println("User updated successfully!");
           } else {
               response.getWriter().println("Update failed!");
           }
       }

       private void deleteUser(HttpServletRequest request, HttpServletResponse response)
               throws IOException {
           int id = Integer.parseInt(request.getParameter("id"));
           if (userDAO.deleteUser(id)) {
               response.getWriter().println("User deleted successfully!");
           } else {
               response.getWriter().println("Delete failed!");
           }
       }
}