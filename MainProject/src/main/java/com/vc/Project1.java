package com.vc;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class Project1 extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String lname = request.getParameter("l.name");
        String lpass = request.getParameter("l.pass");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jee", "root", "Mayya@123");

            PreparedStatement st = con.prepareStatement(
                "select username from user where username=? and password=?"
            );
            st.setString(1, lname);
            st.setString(2, lpass);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                request.getSession().setAttribute("username", lname);
                request.getRequestDispatcher("home.jsp").forward(request, response);
            } else {
                out.println("<h3>Login unsuccessful. Try again.</h3>");
                request.getRequestDispatcher("error.html").include(request, response);
            }

            rs.close();
            st.close();
            con.close();
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            response.sendRedirect("error.html");
        }
    }
}