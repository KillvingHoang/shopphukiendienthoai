package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.Order;
import com.hutech.phoneaccessories.model.User;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "AdminOrderServlet", urlPatterns = {"/admin/orders"})
public class AdminOrderServlet extends HttpServlet {

    private boolean isAdmin(HttpSession session) {
        if (session == null) return false;
        Object obj = session.getAttribute("currentUser");
        if (obj instanceof User) {
            User user = (User) obj;
            return "ADMIN".equalsIgnoreCase(user.getRole());
        }
        return false;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (!isAdmin(session)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List<Order> orders = DataStore.getAllOrders();
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/admin-orders.jsp").forward(request, response);
    }
}
