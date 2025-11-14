<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="header.jspf" />

<h2 class="mb-3">Danh sách phụ kiện điện thoại</h2>

<form class="row g-2 mb-3" method="get" action="${pageContext.request.contextPath}/home">
    <div class="col-md-4">
        <input type="text" name="q" value="${param.q}" class="form-control" placeholder="Tìm kiếm sản phẩm...">
    </div>
    <div class="col-md-3">
        <select name="categoryId" class="form-select">
            <option value="">-- Tất cả danh mục --</option>
            <c:forEach items="${categories}" var="c">
                <option value="${c.id}" ${c.id == requestScope.activeCategoryId ? 'selected' : ''}>
                    ${c.name}
                </option>
            </c:forEach>
        </select>
    </div>
    <div class="col-md-2">
        <button type="submit" class="btn btn-primary w-100">Lọc</button>
    </div>
</form>

<c:if test="${empty products}">
    <div class="alert alert-warning">Không tìm thấy sản phẩm phù hợp.</div>
</c:if>

<div class="row g-3">
    <c:forEach items="${products}" var="p">
        <div class="col-md-3">
            <div class="card h-100">
                <div class="ratio ratio-4x3 bg-light">
                    <!-- Demo: dùng màu nền thay cho hình thật -->
                    <div class="d-flex align-items-center justify-content-center text-secondary">
                        ${p.name}
                    </div>
                </div>
                <div class="card-body d-flex flex-column">
                    <h6 class="card-title text-truncate">${p.name}</h6>
                    <p class="card-text text-muted small flex-grow-1">
                        <c:out value="${p.description}" />
                    </p>
                    <div class="fw-bold text-danger mb-2">
                        <fmt:formatNumber value="${p.price}" type="number" /> đ
                    </div>
                    <a href="${pageContext.request.contextPath}/product?id=${p.id}" class="btn btn-outline-primary btn-sm w-100 mb-1">
                        Xem chi tiết
                    </a>
                    <form method="post" action="${pageContext.request.contextPath}/cart">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="productId" value="${p.id}">
                        <input type="hidden" name="quantity" value="1">
                        <button type="submit" class="btn btn-primary btn-sm w-100">Thêm vào giỏ</button>
                    </form>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<jsp:include page="footer.jspf" />
