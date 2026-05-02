<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle} - Library</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4f8; }
        header { background: linear-gradient(135deg, #1a1a2e, #16213e); color: white; padding: 18px 40px; }
        header h1 { font-size: 22px; }
        nav { background: #0f3460; padding: 10px 40px; display: flex; gap: 20px; }
        nav a { color: #e0e0e0; text-decoration: none; font-size: 14px; padding: 6px 14px;
                border-radius: 4px; transition: background 0.2s; }
        nav a:hover { background: rgba(255,255,255,0.15); color: white; }
        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }
        .form-card { background: white; border-radius: 12px; padding: 36px;
                     box-shadow: 0 4px 20px rgba(0,0,0,0.1); }
        .form-card h2 { font-size: 22px; color: #333; margin-bottom: 24px;
                         border-bottom: 2px solid #764ba2; padding-bottom: 12px; }
        .form-group { margin-bottom: 20px; }
        label { display: block; font-size: 13px; font-weight: 600; color: #555;
                margin-bottom: 6px; text-transform: uppercase; letter-spacing: 0.5px; }
        input[type="text"], input[type="number"], select {
            width: 100%; padding: 11px 14px; border: 1px solid #ddd; border-radius: 6px;
            font-size: 15px; color: #333; transition: border 0.2s; outline: none;
            background: white; }
        input:focus, select:focus { border-color: #764ba2; box-shadow: 0 0 0 3px rgba(118,75,162,0.15); }
        .btn-row { display: flex; gap: 12px; margin-top: 28px; }
        .btn-submit { background: linear-gradient(135deg, #764ba2, #667eea); color: white;
                      padding: 12px 28px; border: none; border-radius: 6px; font-size: 15px;
                      font-weight: 600; cursor: pointer; }
        .btn-submit:hover { opacity: 0.9; }
        .btn-cancel { background: #e0e0e0; color: #555; padding: 12px 28px; border-radius: 6px;
                      text-decoration: none; font-size: 15px; font-weight: 600; }
        .btn-cancel:hover { background: #ccc; }
        .alert-error { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb;
                       padding: 12px 16px; border-radius: 6px; margin-bottom: 16px; }
    </style>
</head>
<body>
<header><h1>📚 Library Management System</h1></header>
<nav>
    <a href="/">🏠 Home</a>
    <a href="/authors">👤 Authors</a>
    <a href="/books">📖 Books</a>
</nav>
<div class="container">
    <div class="form-card">
        <h2>📖 ${pageTitle}</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert-error">❌ ${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${book.id != null}">
                <form action="/books/update/${book.id}" method="post">
            </c:when>
            <c:otherwise>
                <form action="/books/save" method="post">
            </c:otherwise>
        </c:choose>

            <div class="form-group">
                <label for="title">Book Title</label>
                <input type="text" id="title" name="title" value="${book.title}"
                       placeholder="e.g. 1984" required>
            </div>
            <div class="form-group">
                <label for="genre">Genre</label>
                <input type="text" id="genre" name="genre" value="${book.genre}"
                       placeholder="e.g. Dystopian Fiction" required>
            </div>
            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <input type="number" id="publishedYear" name="publishedYear" value="${book.publishedYear}"
                       placeholder="e.g. 1949" min="1000" max="2025" required>
            </div>
            <div class="form-group">
                <label for="price">Price (USD)</label>
                <input type="number" id="price" name="price" value="${book.price}"
                       placeholder="e.g. 9.99" step="0.01" min="0" required>
            </div>
            <div class="form-group">
                <label for="authorId">Author</label>
                <select id="authorId" name="authorId" required>
                    <option value="">-- Select an Author --</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}"
                            <c:if test="${book.author != null && book.author.id == author.id}">selected</c:if>>
                            ${author.name} (${author.nationality})
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="btn-row">
                <button type="submit" class="btn-submit">💾 Save Book</button>
                <a href="/books" class="btn-cancel">Cancel</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
