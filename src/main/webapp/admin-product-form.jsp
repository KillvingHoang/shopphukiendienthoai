<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="header.jspf" />

<h2>
    <c:choose>
        <c:when test="${empty product}">Thêm sản phẩm mới</c:when>
        <c:otherwise>Cập nhật sản phẩm</c:otherwise>
    </c:choose>
</h2>

<form method="post" action="${pageContext.request.contextPath}/admin/products" style="max-width: 600px;" class="mt-3">
    <c:if test="${not empty product}">
        <input type="hidden" name="id" value="${product.id}">
    </c:if>

    <div class="mb-3">
        <label class="form-label">Tên sản phẩm</label>
        <input type="text" name="name" class="form-control" value="${product.name}">
    </div>
    <div class="mb-3">
        <label class="form-label">Mô tả</label>
        <textarea name="description" rows="3" class="form-control">${product.description}</textarea>
    </div>
    <div class="mb-3">
        <label class="form-label">Giá</label>
        <input type="number" step="1000" min="0" name="price" class="form-control" value="${product.price}">
    </div>
    <div class="mb-3">
        <label class="form-label">Tồn kho</label>
        <input type="number" min="0" name="stock" class="form-control" value="${product.stock}">
    </div>
    <div class="mb-3">
        <label class="form-label">Đường dẫn hình ảnh (tuỳ chọn)</label>
        <input type="text" name="image" class="form-control" value="${product.image}">
    </div>
    <div class="mb-3">
        <label class="form-label">Danh mục</label>
        <select name="categoryId" class="form-select">
            <c:forEach items="${categories}" var="c">
                <option value="${c.id}" ${product.categoryId == c.id ? 'selected' : ''}>
                    ${c.name}
                </option>
            </c:forEach>
        </select>
    </div>
    <button type="submit" class="btn btn-success">Lưu</button>
    <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-secondary">Hủy</a>
</form>

<jsp:include page="footer.jspf" />
