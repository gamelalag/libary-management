<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý Thư viện</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <style>
        .book-img { width: 80px; height: 110px; object-fit: cover; border-radius: 5px; }
        .table-middle td { vertical-align: middle; }
    </style>
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
            <h3 class="mb-0">Danh Mục Sách Thư Viện</h3>

            <%-- SỬA: Kiểm tra acc tồn tại VÀ role bằng 1 --%>
            <c:if test="${not empty sessionScope.acc && sessionScope.acc.role == 1}">
                <a href="books?action=add" class="btn btn-success">
                    <i class="bi bi-plus-circle"></i> Thêm Sách Mới
                </a>
            </c:if>
        </div>

        <div class="card-body">
            <c:if test="${not empty sessionScope.message}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i> ${sessionScope.message}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <c:remove var="message" scope="session" />
            </c:if>

            <table class="table table-hover table-middle">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Hình ảnh</th>
                    <th>Tên Sách</th>
                    <th>Tác Giả</th>
                    <th>Số Lượng</th>
                    <%-- SỬA: Đồng bộ điều kiện --%>
                    <c:if test="${sessionScope.acc.role == 1}">
                        <th class="text-center">Hành động</th>
                    </c:if>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${listS}" var="book">
                    <tr>
                        <td>#${book.id}</td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty book.image}">
                                    <img src="${pageContext.request.contextPath}/uploads/${book.image}"
                                         class="book-img shadow-sm" alt="cover">
                                </c:when>
                                <c:otherwise>
                                    <div class="bg-secondary text-white text-center p-2 rounded small" style="width: 80px">No Image</div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td class="fw-bold">${book.title}</td>
                        <td>${book.author}</td>
                        <td><span class="badge bg-info text-dark">${book.quantity} quyển</span></td>

                            <%-- SỬA: Đồng bộ điều kiện --%>
                        <c:if test="${sessionScope.acc.role == 1}">
                            <td class="text-center">
                                <a href="books?action=edit&id=${book.id}" class="btn btn-outline-primary btn-sm me-1">
                                    <i class="bi bi-pencil"></i> Sửa
                                </a>
                                <a href="books?action=delete&id=${book.id}"
                                   class="btn btn-outline-danger btn-sm"
                                   onclick="return confirm('Xóa cuốn sách này?')">
                                    <i class="bi bi-trash"></i> Xóa
                                </a>
                            </td>
                        </c:if>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <div class="card-footer bg-white d-flex justify-content-between align-items-center">
            <c:choose>
                <c:when test="${not empty sessionScope.acc}">
                    <span class="text-muted small">
                        Đang đăng nhập: <strong>${sessionScope.acc.username}</strong>
                        (<span class="badge ${sessionScope.acc.role == 1 ? 'bg-danger' : 'bg-secondary'}">
                            ${sessionScope.acc.role == 1 ? 'Quản trị viên' : 'Người dùng'}
                    </span>)
                    </span>
                </c:when>
                <c:otherwise>
                    <span class="text-danger small">Chưa đăng nhập!</span>
                </c:otherwise>
            </c:choose>
            <a href="logout" class="btn btn-sm btn-outline-secondary">Đăng xuất</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>