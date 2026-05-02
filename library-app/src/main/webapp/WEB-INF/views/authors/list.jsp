<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Library - Authors</title>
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

        .container { max-width: 1000px; margin: 30px auto; padding: 0 20px; }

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
        .btn-primary { background: #27ae60; color: white; }
        .btn-primary:hover { background: #229954; }
        .btn-warning { background: #f39c12; color: white; }
        .btn-warning:hover { background: #e67e22; }
        .btn-info { background: #17a2b8; color: white; }
        .btn-info:hover { background: #138496; }
        .btn-sm { padding: 5px 12px; font-size: 13px; }

        .alert { padding: 12px 18px; border-radius: 5px; margin-bottom: 20px; font-size: 14px; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-danger  { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }

        .card {
            background: white; border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08); overflow: hidden;
        }

        table { width: 100%; border-collapse: collapse; }
        thead { background: #27ae60; color: white; }
        thead th { padding: 13px 16px; text-align: left; font-weight: 500; font-size: 14px; }
        tbody tr { border-bottom: 1px solid #e8ecf0; transition: background 0.15s; }
        tbody tr:hover { background: #f8f9fa; }
        tbody td { padding: 12px 16px; font-size: 14px; }

        .actions { display: flex; gap: 8px; }
        .empty-state { text-align: center; padding: 60px 20px; color: #888; }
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
        <h2>All Authors</h2>
        <a href="/authors/add" class="btn btn-primary">+ Add New Author</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div class="card">
        <c:choose>
            <c:when test="${empty authors}">
                <div class="empty-state">
                    <p>No authors found.</p>
                    <a href="/authors/add" class="btn btn-primary">Add First Author</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Nationality</th>
                            <th>Email</th>
                            <th>Birth Year</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="author" items="${authors}" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td><strong>${author.name}</strong></td>
                            <td>${author.nationality}</td>
                            <td>${author.email}</td>
                            <td>${author.birthYear}</td>
                            <td>
                                <div class="actions">
                                    <a href="/authors/edit/${author.id}" class="btn btn-warning btn-sm">Edit</a>
                                    <a href="/authors/view/${author.id}" class="btn btn-info btn-sm">View Books</a>
                                </div>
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
