<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2>Giỏ hàng của bạn</h2>

<c:if test="${empty cartItems}">
    <div class="alert alert-info mt-3">
        Giỏ hàng của bạn đang trống. 
        <a href="${pageContext.request.contextPath}/home" class="alert-link">Tiếp tục mua sắm</a>.
    </div>
</c:if>

<c:if test="${not empty cartItems}">
    <form method="post" action="${pageContext.request.contextPath}/cart">
        <input type="hidden" name="action" value="update">
        <div class="table-responsive mt-3">
            <table class="table table-bordered align-middle">
                <thead class="table-light">
                <tr>
                    <th>Sản phẩm</th>
                    <th style="width: 120px;">Đơn giá</th>
                    <th style="width: 120px;">Số lượng</th>
                    <th style="width: 120px;">Thành tiền</th>
                    <th style="width: 80px;"></th>
                </tr>
                </thead>
                <tbody>
                <c:set var="total" value="0" />
                <c:forEach items="${cartItems}" var="item">
                    <tr>
                        <td>
                            <strong>${item.product.name}</strong>
                            <div class="text-muted small">
                                <c:out value="${item.product.description}" />
                            </div>
                        </td>
                        <td>
                            <fmt:formatNumber value="${item.product.price}" type="number" /> đ
                        </td>
                        <td>
                            <input type="hidden" name="productId" value="${item.product.id}">
                            <input type="number" name="quantity" value="${item.quantity}" min="1" class="form-control form-control-sm">
                        </td>
                        <td>
                            <fmt:formatNumber value="${item.subTotal}" type="number" /> đ
                        </td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/cart">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="productId" value="${item.product.id}">
                                <button type="submit" class="btn btn-sm btn-outline-danger">Xóa</button>
                            </form>
                        </td>
                    </tr>
                    <c:set var="total" value="${total + item.subTotal}" />
                </c:forEach>
                </tbody>
                <tfoot>
                <tr>
                    <th colspan="3" class="text-end">Tổng cộng:</th>
                    <th colspan="2" class="text-danger">
                        <fmt:formatNumber value="${total}" type="number" /> đ
                    </th>
                </tr>
                </tfoot>
            </table>
        </div>
        <div class="d-flex justify-content-between mt-3">
            <div>
                <button type="submit" class="btn btn-outline-primary">Cập nhật giỏ hàng</button>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-link">Tiếp tục mua sắm</a>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/checkout" class="btn btn-success">Thanh toán</a>
            </div>
        </div>
    </form>
</c:if>

<jsp:include page="footer.jspf" />
