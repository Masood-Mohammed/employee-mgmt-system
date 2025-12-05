package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String rollNumber = request.getParameter("rollNumber");
        String password = request.getParameter("password");

        if (rollNumber.equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("username", rollNumber);

            Cookie userCookie = new Cookie("username", rollNumber);
            userCookie.setMaxAge(3600);
            response.addCookie(userCookie);

            response.sendRedirect("home.jsp");
        } else {
            response.sendRedirect("login.html");
        }
    }
}
