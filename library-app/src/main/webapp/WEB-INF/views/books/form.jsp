<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Library - ${formTitle}</title>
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

        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }

        .card {
            background: white; border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1); padding: 30px;
        }

        .card h2 { font-size: 20px; color: #2c3e50; margin-bottom: 25px;
            border-bottom: 2px solid #3498db; padding-bottom: 10px; }

        .form-group { margin-bottom: 18px; }
        .form-group label { display: block; font-size: 14px; font-weight: 500;
            color: #555; margin-bottom: 6px; }
        .form-group input, .form-group select {
            width: 100%; padding: 10px 13px; border: 1px solid #dce1e7;
            border-radius: 5px; font-size: 14px; color: #333;
            transition: border-color 0.2s;
        }
        .form-group input:focus, .form-group select:focus {
            outline: none; border-color: #3498db;
            box-shadow: 0 0 0 3px rgba(52,152,219,0.15);
        }

        .form-actions { display: flex; gap: 12px; margin-top: 25px; }

        .btn {
            padding: 10px 22px; border-radius: 5px; border: none;
            font-size: 14px; font-weight: 500; cursor: pointer;
            text-decoration: none; display: inline-block;
        }
        .btn-primary { background: #3498db; color: white; }
        .btn-primary:hover { background: #2980b9; }
        .btn-secondary { background: #95a5a6; color: white; }
        .btn-secondary:hover { background: #7f8c8d; }

        .alert { padding: 12px 18px; border-radius: 5px; margin-bottom: 20px; font-size: 14px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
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
    <div class="card">
        <h2>${formTitle}</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${isEdit}">
                <form:form method="post" action="/books/edit/${book.id}" modelAttribute="book">
            </c:when>
            <c:otherwise>
                <form:form method="post" action="/books/add" modelAttribute="book">
            </c:otherwise>
        </c:choose>

            <div class="form-group">
                <label for="title">Book Title *</label>
                <form:input path="title" id="title" placeholder="Enter book title" required="true"/>
            </div>

            <div class="form-group">
                <label for="genre">Genre</label>
                <form:input path="genre" id="genre" placeholder="e.g. Fiction, Fantasy, Romance"/>
            </div>

            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <form:input path="publishedYear" id="publishedYear" type="number"
                            placeholder="e.g. 2023" min="1000" max="2099"/>
            </div>

            <div class="form-group">
                <label for="isbn">ISBN</label>
                <form:input path="isbn" id="isbn" placeholder="e.g. 978-0000000000"/>
            </div>

            <div class="form-group">
                <label for="author">Author *</label>
                <form:select path="author.id" id="author">
                    <option value="">-- Select Author --</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}"
                            <c:if test="${book.author != null && book.author.id == author.id}">selected</c:if>>
                            ${author.name}
                        </option>
                    </c:forEach>
                </form:select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${isEdit ? 'Update Book' : 'Add Book'}
                </button>
                <a href="/books" class="btn btn-secondary">Cancel</a>
            </div>

        </form:form>
    </div>
</div>

</body>
</html>
