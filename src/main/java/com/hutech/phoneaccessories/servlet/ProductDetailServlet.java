package com.hutech.phoneaccessories.servlet;

import com.hutech.phoneaccessories.model.Product;
import com.hutech.phoneaccessories.repository.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(name = "ProductDetailServlet", urlPatterns = {"/product"})
public class ProductDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        try {
            int id = Integer.parseInt(idParam);
            Product product = DataStore.getProductById(id);
            if (product == null) {
                request.setAttribute("errorMessage", "Sản phẩm không tồn tại.");
            } else {
                request.setAttribute("product", product);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Mã sản phẩm không hợp lệ.");
        }
        request.getRequestDispatcher("/product-detail.jsp").forward(request, response);
    }
}
