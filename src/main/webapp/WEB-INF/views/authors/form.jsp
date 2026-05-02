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
                         border-bottom: 2px solid #667eea; padding-bottom: 12px; }
        .form-group { margin-bottom: 20px; }
        label { display: block; font-size: 13px; font-weight: 600; color: #555;
                margin-bottom: 6px; text-transform: uppercase; letter-spacing: 0.5px; }
        input[type="text"], input[type="email"], input[type="number"] {
            width: 100%; padding: 11px 14px; border: 1px solid #ddd; border-radius: 6px;
            font-size: 15px; color: #333; transition: border 0.2s; outline: none; }
        input:focus { border-color: #667eea; box-shadow: 0 0 0 3px rgba(102,126,234,0.15); }
        .btn-row { display: flex; gap: 12px; margin-top: 28px; }
        .btn-submit { background: linear-gradient(135deg, #667eea, #764ba2); color: white;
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
        <h2>👤 ${pageTitle}</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert-error">❌ ${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${author.id != null}">
                <form action="/authors/update/${author.id}" method="post">
            </c:when>
            <c:otherwise>
                <form action="/authors/save" method="post">
            </c:otherwise>
        </c:choose>

            <div class="form-group">
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name" value="${author.name}"
                       placeholder="e.g. George Orwell" required>
            </div>
            <div class="form-group">
                <label for="nationality">Nationality</label>
                <input type="text" id="nationality" name="nationality" value="${author.nationality}"
                       placeholder="e.g. British" required>
            </div>
            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <input type="number" id="birthYear" name="birthYear" value="${author.birthYear}"
                       placeholder="e.g. 1903" min="1000" max="2025" required>
            </div>
            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" value="${author.email}"
                       placeholder="e.g. author@example.com" required>
            </div>
            <div class="btn-row">
                <button type="submit" class="btn-submit">💾 Save Author</button>
                <a href="/authors" class="btn-cancel">Cancel</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
