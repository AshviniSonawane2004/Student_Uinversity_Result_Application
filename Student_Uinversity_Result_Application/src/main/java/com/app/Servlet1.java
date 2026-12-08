
package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/serv1")
public class Servlet1 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        
        int prnnumber = Integer.parseInt(
                request.getParameter("studPRN"));

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student",
                    "root",
                    "student");

          
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student_info WHERE PRN = ?");

           
            ps.setInt(1, prnnumber);

            
            ResultSet rs = ps.executeQuery();

            
            if (rs.next()) {

                String name = rs.getString("name");
                double sub1 = rs.getDouble("sub1");
                double sub2 = rs.getDouble("sub2");

                double total = sub1 + sub2;
                double avg = total / 2.0;

                pw.println("<h1>Student Result</h1>");
                pw.println("PRN: " + prnnumber + "<br>");
                pw.println("Name: " + name + "<br>");
                pw.println("Subject 1: " + sub1 + "<br>");
                pw.println("Subject 2: " + sub2 + "<br>");
                pw.println("Total: " + total + "<br>");
                pw.println("Average: " + avg);

            } else {
                pw.println("Student not found!");
            }

          
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
            pw.println("Something went wrong!");
        }
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
