<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2>Danh sách đơn hàng</h2>

<c:if test="${empty orders}">
    <div class="alert alert-info mt-3">Chưa có đơn hàng nào.</div>
</c:if>

<c:if test="${not empty orders}">
    <div class="table-responsive mt-3">
        <table class="table table-bordered align-middle">
            <thead class="table-light">
            <tr>
                <th>Mã đơn</th>
                <th>Khách hàng</th>
                <th>SĐT</th>
                <th>Địa chỉ</th>
                <th>Thời gian</th>
                <th>Tổng tiền</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${orders}" var="o">
                <tr>
                    <td>#${o.id}</td>
                    <td>${o.customerName}</td>
                    <td>${o.phone}</td>
                    <td>${o.address}</td>
                    <td>${o.createdAt}</td>
                    <td>
                        <fmt:formatNumber value="${o.totalAmount}" type="number" /> đ
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</c:if>

<a href="${pageContext.request.contextPath}/admin/products" class="btn btn-secondary mt-3">Quay lại quản trị sản phẩm</a>

<jsp:include page="footer.jspf" />
