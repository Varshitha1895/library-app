<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Author - ${author.name}</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #333; }
        .navbar {
            background: #2c3e50; color: white; padding: 14px 30px;
            display: flex; justify-content: space-between; align-items: center;
        }
        .navbar h1 { font-size: 22px; }
        .navbar a { color: #ecf0f1; text-decoration: none; margin-left: 20px; font-size: 15px; }
        .container { max-width: 800px; margin: 30px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); padding: 25px; margin-bottom: 20px; }
        .author-info h2 { font-size: 22px; color: #2c3e50; margin-bottom: 15px; }
        .info-row { display: flex; margin-bottom: 10px; font-size: 14px; }
        .info-label { font-weight: 600; width: 130px; color: #555; }
        .section-title { font-size: 18px; color: #2c3e50; margin-bottom: 15px; border-bottom: 2px solid #3498db; padding-bottom: 8px; }
        table { width: 100%; border-collapse: collapse; }
        thead { background: #3498db; color: white; }
        th, td { padding: 11px 14px; text-align: left; font-size: 14px; }
        tbody tr { border-bottom: 1px solid #eee; }
        tbody tr:hover { background: #f8f9fa; }
        .btn { display: inline-block; padding: 8px 16px; border-radius: 5px; text-decoration: none; font-size: 14px; }
        .btn-secondary { background: #95a5a6; color: white; }
        .empty { color: #888; font-size: 14px; padding: 15px 0; }
    </style>
</head>
<body>
<div class="navbar">
    <h1>📚 Library Management System</h1>
    <div><a href="/books">Books</a><a href="/authors">Authors</a></div>
</div>
<div class="container">
    <div class="card author-info">
        <h2>${author.name}</h2>
        <div class="info-row"><span class="info-label">Nationality:</span><span>${author.nationality}</span></div>
        <div class="info-row"><span class="info-label">Email:</span><span>${author.email}</span></div>
        <div class="info-row"><span class="info-label">Birth Year:</span><span>${author.birthYear}</span></div>
        <br/>
        <a href="/authors/edit/${author.id}" class="btn" style="background:#f39c12;color:white;">Edit Author</a>
        &nbsp;<a href="/authors" class="btn btn-secondary">Back to Authors</a>
    </div>

    <div class="card">
        <div class="section-title">Books by ${author.name}</div>
        <c:choose>
            <c:when test="${empty author.books}">
                <p class="empty">No books found for this author.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead><tr><th>#</th><th>Title</th><th>Genre</th><th>Year</th><th>ISBN</th></tr></thead>
                    <tbody>
                        <c:forEach var="book" items="${author.books}" varStatus="s">
                        <tr>
                            <td>${s.count}</td>
                            <td><strong>${book.title}</strong></td>
                            <td>${book.genre}</td>
                            <td>${book.publishedYear}</td>
                            <td>${book.isbn}</td>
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
