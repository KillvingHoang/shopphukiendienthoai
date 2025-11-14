package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.*;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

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
        if (cart.isEmpty()) {
            request.setAttribute("errorMessage", "Giỏ hàng đang trống, vui lòng chọn sản phẩm trước khi thanh toán.");
        }
        request.setAttribute("cartItems", cart);
        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<CartItem> cart = getCart(session);

        if (cart.isEmpty()) {
            request.setAttribute("errorMessage", "Giỏ hàng đang trống, vui lòng chọn sản phẩm trước khi thanh toán.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        String customerName = request.getParameter("customerName");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        if (customerName == null || customerName.isBlank()
                || phone == null || phone.isBlank()
                || address == null || address.isBlank()) {

            request.setAttribute("errorMessage", "Vui lòng nhập đầy đủ họ tên, số điện thoại và địa chỉ giao hàng.");
            request.setAttribute("cartItems", cart);
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        User currentUser = (User) session.getAttribute("currentUser");

        double total = 0;
        for (CartItem item : cart) {
            total += item.getSubTotal();
        }

        Order order = new Order();
        order.setCustomerName(customerName);
        order.setPhone(phone);
        order.setAddress(address);
        order.setUser(currentUser);
        order.setCreatedAt(LocalDateTime.now());
        order.setItems(new ArrayList<>(cart));
        order.setTotalAmount(total);

        DataStore.addOrder(order);

        // Clear cart
        cart.clear();

        request.setAttribute("order", order);
        request.getRequestDispatcher("/checkout-success.jsp").forward(request, response);
    }
}
