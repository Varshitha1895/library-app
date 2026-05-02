<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>${book.id == null ? 'Add New Book' : 'Update Book'}</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>${book.id == null ? 'Add New Book' : 'Update Book'}</h1>

        <c:if test="${not empty errorMessage}">
            <div class="message error">${errorMessage}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/books${book.id == null ? '' : '/update/'.concat(book.id)}" method="post">
            <div class="form-group">
                <label for="title">Title:</label>
                <input type="text" id="title" name="title" value="${book.title}" required />
            </div>
            
            <div class="form-group">
                <label for="isbn">ISBN:</label>
                <input type="text" id="isbn" name="isbn" value="${book.isbn}" required />
            </div>

            <div class="form-group">
                <label for="author">Author:</label>
                <select id="author" name="author.id" required>
                    <option value="">Select an Author</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}" ${book.author != null && book.author.id == author.id ? 'selected' : ''}>${author.name}</option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit">${book.id == null ? 'Save Book' : 'Update Book'}</button>
            <a href="${pageContext.request.contextPath}/books" class="button edit" style="margin-left: 10px;">Cancel</a>
        </form>
    </div>
</body>
</html>
