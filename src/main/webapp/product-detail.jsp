<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<c:choose>
    <c:when test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:when>
    <c:when test="${empty product}">
        <div class="alert alert-warning">Không tìm thấy thông tin sản phẩm.</div>
    </c:when>
    <c:otherwise>
        <div class="row">
            <div class="col-md-5">
                <div class="ratio ratio-4x3 bg-light mb-3">
                    <div class="d-flex align-items-center justify-content-center text-secondary">
                        Hình minh họa sản phẩm
                    </div>
                </div>
            </div>
            <div class="col-md-7">
                <h3>${product.name}</h3>
                <p class="text-muted">
                    <c:out value="${product.description}" />
                </p>
                <p class="h5 text-danger">
                    <fmt:formatNumber value="${product.price}" type="number" /> đ
                </p>
                <p>
                    Tồn kho: 
                    <c:choose>
                        <c:when test="${product.stock > 0}">
                            <span class="text-success">${product.stock} sản phẩm</span>
                        </c:when>
                        <c:otherwise>
                            <span class="text-danger">Hết hàng</span>
                        </c:otherwise>
                    </c:choose>
                </p>

                <form method="post" action="${pageContext.request.contextPath}/cart" class="row g-2 align-items-end">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="productId" value="${product.id}">
                    <div class="col-auto">
                        <label class="form-label">Số lượng</label>
                        <input type="number" name="quantity" value="1" min="1" class="form-control" style="width: 100px;">
                    </div>
                    <div class="col-auto">
                        <button type="submit" class="btn btn-primary mt-4"
                                <c:if test="${product.stock <= 0}">disabled</c:if>>
                            Thêm vào giỏ hàng
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="footer.jspf" />
