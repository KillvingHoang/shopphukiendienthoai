package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.Category;
import com.hutech.phoneaccessories.model.Product;
import com.hutech.phoneaccessories.model.User;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "AdminProductServlet", urlPatterns = {"/admin/products"})
public class AdminProductServlet extends HttpServlet {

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

        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            List<Product> products = DataStore.getAllProducts();
            request.setAttribute("products", products);
            request.getRequestDispatcher("/admin-products.jsp").forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            String idParam = request.getParameter("id");
            try {
                int id = Integer.parseInt(idParam);
                Product product = DataStore.getProductById(id);
                request.setAttribute("product", product);
            } catch (NumberFormatException ignored) {}
            List<Category> categories = DataStore.getAllCategories();
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/admin-product-form.jsp").forward(request, response);
        } else if ("add".equals(action)) {
            List<Category> categories = DataStore.getAllCategories();
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/admin-product-form.jsp").forward(request, response);
        } else if ("delete".equals(action)) {
            String idParam = request.getParameter("id");
            try {
                int id = Integer.parseInt(idParam);
                DataStore.deleteProduct(id);
            } catch (NumberFormatException ignored) {}
            response.sendRedirect(request.getContextPath() + "/admin/products");
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/products");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (!isAdmin(session)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceParam = request.getParameter("price");
        String stockParam = request.getParameter("stock");
        String image = request.getParameter("image");
        String categoryIdParam = request.getParameter("categoryId");

        double price = 0;
        int stock = 0;
        int categoryId = 0;
        try {
            price = Double.parseDouble(priceParam);
        } catch (NumberFormatException ignored) {}
        try {
            stock = Integer.parseInt(stockParam);
        } catch (NumberFormatException ignored) {}
        try {
            categoryId = Integer.parseInt(categoryIdParam);
        } catch (NumberFormatException ignored) {}

        if (idParam == null || idParam.isBlank()) {
            // Add
            Product product = new Product(0, name, description, price, stock, image, categoryId);
            DataStore.addProduct(product);
        } else {
            try {
                int id = Integer.parseInt(idParam);
                Product product = new Product(id, name, description, price, stock, image, categoryId);
                DataStore.updateProduct(product);
            } catch (NumberFormatException ignored) {}
        }

        response.sendRedirect(request.getContextPath() + "/admin/products");
    }
}
