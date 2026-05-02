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
        .navbar a:hover { color: #27ae60; }

        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }

        .card {
            background: white; border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1); padding: 30px;
        }

        .card h2 {
            font-size: 20px; color: #2c3e50; margin-bottom: 25px;
            border-bottom: 2px solid #27ae60; padding-bottom: 10px;
        }

        .form-group { margin-bottom: 18px; }
        .form-group label { display: block; font-size: 14px; font-weight: 500; color: #555; margin-bottom: 6px; }
        .form-group input {
            width: 100%; padding: 10px 13px; border: 1px solid #dce1e7;
            border-radius: 5px; font-size: 14px; color: #333;
        }
        .form-group input:focus {
            outline: none; border-color: #27ae60;
            box-shadow: 0 0 0 3px rgba(39,174,96,0.15);
        }

        .form-actions { display: flex; gap: 12px; margin-top: 25px; }

        .btn {
            padding: 10px 22px; border-radius: 5px; border: none;
            font-size: 14px; font-weight: 500; cursor: pointer;
            text-decoration: none; display: inline-block;
        }
        .btn-success   { background: #27ae60; color: white; }
        .btn-success:hover { background: #229954; }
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
                <form:form method="post" action="/authors/edit/${author.id}" modelAttribute="author">
            </c:when>
            <c:otherwise>
                <form:form method="post" action="/authors/add" modelAttribute="author">
            </c:otherwise>
        </c:choose>

            <div class="form-group">
                <label>Full Name *</label>
                <form:input path="name" placeholder="Enter author's full name" required="true"/>
            </div>

            <div class="form-group">
                <label>Nationality</label>
                <form:input path="nationality" placeholder="e.g. British, American, Japanese"/>
            </div>

            <div class="form-group">
                <label>Email</label>
                <form:input path="email" type="email" placeholder="author@example.com"/>
            </div>

            <div class="form-group">
                <label>Birth Year</label>
                <form:input path="birthYear" type="number" placeholder="e.g. 1965" min="1000" max="2099"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-success">
                    ${isEdit ? 'Update Author' : 'Add Author'}
                </button>
                <a href="/authors" class="btn btn-secondary">Cancel</a>
            </div>

        </form:form>
    </div>
</div>

</body>
</html>
