<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm Sách Mới</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .form-container {
            max-width: 500px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>

<div class="container">
    <div class="form-container">
        <h2 class="text-center mb-4 text-primary">Thêm Sách Mới</h2>
        <form action="books" method="post" enctype="multipart/form-data">
            <div class="mb-3">
                <label class="form-label font-weight-bold">Tên sách</label>
                <input type="text" name="title" class="form-control" placeholder="Nhập tên sách..." required>
            </div>

            <div class="mb-3">
                <label class="form-label">Tác giả</label>
                <input type="text" name="author" class="form-control" placeholder="Nhập tên tác giả..." required>
            </div>

            <div class="mb-3">
                <label class="form-label">Số lượng</label>
                <input type="number" name="quantity" class="form-control" placeholder="Ví dụ: 10" min="1" required>
            </div>

            <div class="mb-4">
                <label class="form-label">Ảnh bìa sách</label>
                <input type="file" name="image" class="form-control" accept="image/*">
                <div class="form-text">Hỗ trợ định dạng: JPG, PNG, WebP.</div>
            </div>

            <div class="d-grid gap-2">
                <button type="submit" class="btn btn-primary btn-lg">
                    <i class="bi bi-plus-circle"></i> Thêm vào thư viện
                </button>
                <a href="books" class="btn btn-outline-secondary">Quay lại danh sách</a>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>