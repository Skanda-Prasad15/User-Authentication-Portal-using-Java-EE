package com.vc;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")
public class Project extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String name = request.getParameter("r.name");
        String pass = request.getParameter("r.password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jee", "root", "Mayya@123");

            PreparedStatement st = con.prepareStatement(
                "select * from user where username=?"
            );
            st.setString(1, name);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                out.println("<h3>User already exists. Please login or use a different username.</h3>");
                request.getRequestDispatcher("login.html").include(request, response);
            } else {
                PreparedStatement insertStmt = con.prepareStatement(
                    "insert into user (username, password) values (?, ?)"
                );
                insertStmt.setString(1, name);
                insertStmt.setString(2, pass);

                int result = insertStmt.executeUpdate();
                if (result > 0) {
                    request.getRequestDispatcher("login.html").forward(request, response);
                } else {
                    out.println("<h3>Registration failed. Please try again.</h3>");
                    request.getRequestDispatcher("register.html").include(request, response);
                }
                insertStmt.close();
            }
            rs.close();
            st.close();
            con.close();
        } catch (Exception e) {
            out.println("<h3>Exception occurred: " + e.getMessage() + "</h3>");
        }
    }
}