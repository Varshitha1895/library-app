<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Library - Books</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #333; }

        .navbar {
            background: #2c3e50; color: white; padding: 14px 30px;
            display: flex; justify-content: space-between; align-items: center;
        }
        .navbar h1 { font-size: 22px; font-weight: 600; }
        .navbar a { color: #ecf0f1; text-decoration: none; margin-left: 20px; font-size: 15px; }
        .navbar a:hover { color: #3498db; }

        .container { max-width: 1100px; margin: 30px auto; padding: 0 20px; }

        .page-header {
            display: flex; justify-content: space-between; align-items: center;
            margin-bottom: 20px;
        }
        .page-header h2 { font-size: 24px; color: #2c3e50; }

        .btn {
            display: inline-block; padding: 9px 18px; border-radius: 5px;
            text-decoration: none; font-size: 14px; font-weight: 500; cursor: pointer;
            border: none; transition: background 0.2s;
        }
        .btn-primary { background: #3498db; color: white; }
        .btn-primary:hover { background: #2980b9; }
        .btn-warning { background: #f39c12; color: white; }
        .btn-warning:hover { background: #e67e22; }
        .btn-sm { padding: 5px 12px; font-size: 13px; }

        .alert {
            padding: 12px 18px; border-radius: 5px; margin-bottom: 20px; font-size: 14px;
        }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-danger  { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }

        .card {
            background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            overflow: hidden;
        }

        table { width: 100%; border-collapse: collapse; }
        thead { background: #2c3e50; color: white; }
        thead th { padding: 13px 16px; text-align: left; font-weight: 500; font-size: 14px; }
        tbody tr { border-bottom: 1px solid #e8ecf0; transition: background 0.15s; }
        tbody tr:hover { background: #f8f9fa; }
        tbody td { padding: 12px 16px; font-size: 14px; }

        .badge {
            display: inline-block; padding: 3px 10px; border-radius: 12px;
            font-size: 12px; font-weight: 500;
        }
        .badge-fantasy    { background: #e8f4f8; color: #1a6e8e; }
        .badge-fiction    { background: #fef3e2; color: #8a5a00; }
        .badge-romance    { background: #fce4ec; color: #880e4f; }
        .badge-historical { background: #e8f5e9; color: #2e7d32; }
        .badge-default    { background: #ede7f6; color: #4527a0; }

        .empty-state {
            text-align: center; padding: 60px 20px; color: #888;
        }
        .empty-state p { margin-bottom: 15px; font-size: 16px; }
    </style>
</head>
<body>

<div class="navbar">
    <h1>📚 Library Management System</h1>
    <div>
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
    </div>
</div>

<div class="container">
    <div class="page-header">
        <h2>All Books</h2>
        <a href="/books/add" class="btn btn-primary">+ Add New Book</a>
    </div>

    <!-- Success / Error Messages -->
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div class="card">
        <c:choose>
            <c:when test="${empty books}">
                <div class="empty-state">
                    <p>No books found in the library.</p>
                    <a href="/books/add" class="btn btn-primary">Add First Book</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Genre</th>
                            <th>Year</th>
                            <th>ISBN</th>
                            <th>Author</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="book" items="${books}" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td><strong>${book.title}</strong></td>
                            <td>
                                <span class="badge badge-default">${book.genre}</span>
                            </td>
                            <td>${book.publishedYear}</td>
                            <td>${book.isbn}</td>
                            <td>${book.author.name}</td>
                            <td>
                                <a href="/books/edit/${book.id}" class="btn btn-warning btn-sm">Edit</a>
                            </td>
                        </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

</body>
</html>
