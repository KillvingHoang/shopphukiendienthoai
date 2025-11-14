<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2>Quản trị sản phẩm</h2>

<div class="mb-3">
    <a href="${pageContext.request.contextPath}/admin/products?action=add" class="btn btn-primary">Thêm sản phẩm mới</a>
    <a href="${pageContext.request.contextPath}/admin/orders" class="btn btn-outline-secondary">Xem đơn hàng</a>
</div>

<c:if test="${empty products}">
    <div class="alert alert-info">Chưa có sản phẩm nào.</div>
</c:if>

<c:if test="${not empty products}">
    <div class="table-responsive">
        <table class="table table-bordered align-middle">
            <thead class="table-light">
            <tr>
                <th>ID</th>
                <th>Tên sản phẩm</th>
                <th>Giá</th>
                <th>Tồn kho</th>
                <th>Danh mục ID</th>
                <th style="width: 140px;">Thao tác</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${products}" var="p">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.name}</td>
                    <td><fmt:formatNumber value="${p.price}" type="number" /> đ</td>
                    <td>${p.stock}</td>
                    <td>${p.categoryId}</td>
                    <td>
                        <a class="btn btn-sm btn-outline-primary"
                           href="${pageContext.request.contextPath}/admin/products?action=edit&id=${p.id}">
                            Sửa
                        </a>
                        <a class="btn btn-sm btn-outline-danger"
                           href="${pageContext.request.contextPath}/admin/products?action=delete&id=${p.id}"
                           onclick="return confirm('Bạn có chắc muốn xóa sản phẩm này?');">
                            Xóa
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</c:if>

<jsp:include page="footer.jspf" />
