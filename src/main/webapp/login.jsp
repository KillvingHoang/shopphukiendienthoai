<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="header.jspf" />

<h2>Đăng nhập</h2>

<c:if test="${not empty errorMessage}">
    <div class="alert alert-danger mt-3">${errorMessage}</div>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/login" class="mt-3" style="max-width: 400px;">
    <div class="mb-3">
        <label class="form-label">Tên đăng nhập</label>
        <input type="text" name="username" class="form-control" value="${param.username}">
    </div>
    <div class="mb-3">
        <label class="form-label">Mật khẩu</label>
        <input type="password" name="password" class="form-control">
    </div>
    <button type="submit" class="btn btn-primary">Đăng nhập</button>
</form>

<p class="mt-3">
    Chưa có tài khoản?
    <a href="${pageContext.request.contextPath}/register">Đăng ký ngay</a>.
</p>

<jsp:include page="footer.jspf" />
