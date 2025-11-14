<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2>Đặt hàng thành công</h2>

<c:if test="${empty order}">
    <div class="alert alert-info mt-3">
        Không tìm thấy thông tin đơn hàng.
        <a href="${pageContext.request.contextPath}/home" class="alert-link">Quay về trang chủ</a>.
    </div>
</c:if>

<c:if test="${not empty order}">
    <div class="alert alert-success mt-3">
        Cảm ơn bạn đã đặt hàng! Mã đơn hàng của bạn là <strong>#${order.id}</strong>.
    </div>
    <h5>Thông tin giao hàng</h5>
    <p>
        Người nhận: <strong>${order.customerName}</strong><br>
        Số điện thoại: <strong>${order.phone}</strong><br>
        Địa chỉ: <strong>${order.address}</strong><br>
        Thời gian đặt: <strong>${order.createdAt}</strong>
    </p>
    <h5>Chi tiết đơn hàng</h5>
    <ul class="list-group mb-3">
        <c:forEach items="${order.items}" var="item">
            <li class="list-group-item d-flex justify-content-between">
                <div>
                    ${item.product.name} - SL: ${item.quantity}
                </div>
                <span>
                    <fmt:formatNumber value="${item.subTotal}" type="number" /> đ
                </span>
            </li>
        </c:forEach>
        <li class="list-group-item d-flex justify-content-between">
            <strong>Tổng cộng</strong>
            <span class="text-danger">
                <fmt:formatNumber value="${order.totalAmount}" type="number" /> đ
            </span>
        </li>
    </ul>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Tiếp tục mua sắm</a>
</c:if>

<jsp:include page="footer.jspf" />
