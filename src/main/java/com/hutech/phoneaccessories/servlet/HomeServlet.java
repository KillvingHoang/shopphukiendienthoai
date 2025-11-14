package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.Category;
import com.hutech.phoneaccessories.model.Product;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String q = request.getParameter("q");
        String categoryIdParam = request.getParameter("categoryId");

        List<Category> categories = DataStore.getAllCategories();
        List<Product> products;

        if (categoryIdParam != null && !categoryIdParam.isBlank()) {
            try {
                int categoryId = Integer.parseInt(categoryIdParam);
                products = DataStore.getProductsByCategory(categoryId);
                request.setAttribute("activeCategoryId", categoryId);
            } catch (NumberFormatException e) {
                products = DataStore.searchProducts(q);
            }
        } else {
            products = DataStore.searchProducts(q);
        }

        request.setAttribute("categories", categories);
        request.setAttribute("products", products);
        request.getRequestDispatcher("/home.jsp").forward(request, response);
    }
}
