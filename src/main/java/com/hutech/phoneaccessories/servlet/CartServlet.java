package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.CartItem;
import com.hutech.phoneaccessories.model.Product;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private List<CartItem> getCart(HttpSession session) {
        Object obj = session.getAttribute("cart");
        if (obj == null) {
            List<CartItem> cart = new ArrayList<>();
            session.setAttribute("cart", cart);
            return cart;
        }
        return (List<CartItem>) obj;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession();
        List<CartItem> cart = getCart(session);
        request.setAttribute("cartItems", cart);
        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        List<CartItem> cart = getCart(session);

        if ("add".equals(action)) {
            String productIdParam = request.getParameter("productId");
            String quantityParam = request.getParameter("quantity");
            int quantity = 1;
            try {
                quantity = Integer.parseInt(quantityParam);
                if (quantity <= 0) quantity = 1;
            } catch (NumberFormatException ignored) {}

            try {
                int productId = Integer.parseInt(productIdParam);
                Product product = DataStore.getProductById(productId);
                if (product != null) {
                    boolean found = false;
                    for (CartItem item : cart) {
                        if (item.getProduct().getId() == productId) {
                            item.setQuantity(item.getQuantity() + quantity);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        cart.add(new CartItem(product, quantity));
                    }
                }
            } catch (NumberFormatException ignored) {}
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        } else if ("update".equals(action)) {
            String[] ids = request.getParameterValues("productId");
            String[] quantities = request.getParameterValues("quantity");
            if (ids != null && quantities != null && ids.length == quantities.length) {
                for (int i = 0; i < ids.length; i++) {
                    try {
                        int productId = Integer.parseInt(ids[i]);
                        int qty = Integer.parseInt(quantities[i]);
                        if (qty <= 0) qty = 1;
                        for (CartItem item : cart) {
                            if (item.getProduct().getId() == productId) {
                                item.setQuantity(qty);
                                break;
                            }
                        }
                    } catch (NumberFormatException ignored) {}
                }
            }
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        } else if ("remove".equals(action)) {
            String productIdParam = request.getParameter("productId");
            try {
                int productId = Integer.parseInt(productIdParam);
                cart.removeIf(item -> item.getProduct().getId() == productId);
            } catch (NumberFormatException ignored) {}
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        } else if ("clear".equals(action)) {
            cart.clear();
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Default: just show cart
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
