/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.shoppingcart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/ShoppingCartServlet")
public class ShoppingCartServlet extends HttpServlet {

    // Add an item to the shopping cart
    private void addItemToCart(HttpSession session, String item) {

        List<String> cart =
                (List<String>) session.getAttribute("cart");

        // Create a new cart if one does not exist
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        // Add the item to the cart
        cart.add(item);
    }

    // Retrieve items from the shopping cart
    private List<String> getCartItems(HttpSession session) {

        List<String> cart =
                (List<String>) session.getAttribute("cart");

        // Return an empty cart if no cart exists
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        return cart;
    }

    // Handle adding items
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get or create the user's session
        HttpSession session = request.getSession();

        // Get item from the request
        String item = request.getParameter("item");

        // Add item to cart
        if (item != null && !item.trim().isEmpty()) {
            addItemToCart(session, item);
        }

        // Redirect to display the cart
        response.sendRedirect("ShoppingCartServlet");
    }

    // Handle retrieving and displaying cart items
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get the user's session
        HttpSession session = request.getSession();

        // Retrieve cart items
        List<String> cart = getCartItems(session);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Shopping Cart</title></head>");
        out.println("<body>");

        out.println("<h1>Shopping Cart</h1>");

        if (cart.isEmpty()) {
            out.println("<p>Your cart is empty.</p>");
        } else {
            out.println("<h2>Items in Cart:</h2>");
            out.println("<ul>");

            for (String item : cart) {
                out.println("<li>" + item + "</li>");
            }

            out.println("</ul>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}