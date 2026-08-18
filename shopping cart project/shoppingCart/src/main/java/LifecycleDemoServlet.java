/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class LifecycleDemoServlet extends HttpServlet {

    // Called when the servlet is first created
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("LifecycleDemoServlet: init() method called.");
    }

    // Called every time the servlet receives a request
    @Override
    protected void service(HttpServletRequest request,
                           HttpServletResponse response)
                           throws ServletException, IOException {

        System.out.println("LifecycleDemoServlet: service() method called.");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Servlet Lifecycle Demo</title></head>");
        out.println("<body>");
        out.println("<h1>Servlet Lifecycle Demo</h1>");
        out.println("<p>The service() method has been called.</p>");
        out.println("</body>");
        out.println("</html>");
    }

    // Called when the servlet is destroyed
    @Override
    public void destroy() {
        System.out.println("LifecycleDemoServlet: destroy() method called.");
    }
}