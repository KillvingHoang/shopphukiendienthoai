<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2>Thanh toán</h2>

<c:if test="${not empty errorMessage}">
    <div class="alert alert-danger mt-3">${errorMessage}</div>
</c:if>

<c:if test="${empty cartItems}">
    <div class="alert alert-info mt-3">
        Giỏ hàng đang trống. 
        <a href="${pageContext.request.contextPath}/home" class="alert-link">Quay về trang chủ</a>.
    </div>
</c:if>

<c:if test="${not empty cartItems}">
    <div class="row mt-3">
        <div class="col-md-6">
            <h5>Thông tin giao hàng</h5>
            <form method="post" action="${pageContext.request.contextPath}/checkout">
                <div class="mb-3">
                    <label class="form-label">Họ tên người nhận</label>
                    <input type="text" name="customerName" class="form-control" value="${param.customerName}">
                </div>
                <div class="mb-3">
                    <label class="form-label">Số điện thoại</label>
                    <input type="text" name="phone" class="form-control" value="${param.phone}">
                </div>
                <div class="mb-3">
                    <label class="form-label">Địa chỉ giao hàng</label>
                    <textarea name="address" rows="3" class="form-control">${param.address}</textarea>
                </div>
                <button type="submit" class="btn btn-success">Xác nhận đặt hàng</button>
            </form>
        </div>
        <div class="col-md-6">
            <h5>Đơn hàng của bạn</h5>
            <ul class="list-group mb-3">
                <c:set var="total" value="0" />
                <c:forEach items="${cartItems}" var="item">
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        <div>
                            <strong>${item.product.name}</strong>
                            <div class="small text-muted">
                                Số lượng: ${item.quantity}
                            </div>
                        </div>
                        <span>
                            <fmt:formatNumber value="${item.subTotal}" type="number" /> đ
                        </span>
                    </li>
                    <c:set var="total" value="${total + item.subTotal}" />
                </c:forEach>
                <li class="list-group-item d-flex justify-content-between">
                    <strong>Tổng cộng</strong>
                    <span class="text-danger">
                        <fmt:formatNumber value="${total}" type="number" /> đ
                    </span>
                </li>
            </ul>
        </div>
    </div>
</c:if>

<jsp:include page="footer.jspf" />
