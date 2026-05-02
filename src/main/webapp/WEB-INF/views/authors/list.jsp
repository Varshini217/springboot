<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors - Library</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4f8; }
        header { background: linear-gradient(135deg, #1a1a2e, #16213e); color: white; padding: 18px 40px; }
        header h1 { font-size: 22px; }
        nav { background: #0f3460; padding: 10px 40px; display: flex; gap: 20px; }
        nav a { color: #e0e0e0; text-decoration: none; font-size: 14px; padding: 6px 14px;
                border-radius: 4px; transition: background 0.2s; }
        nav a:hover, nav a.active { background: rgba(255,255,255,0.15); color: white; }
        .container { max-width: 1100px; margin: 30px auto; padding: 0 20px; }
        .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .page-header h2 { font-size: 24px; color: #333; }
        .btn-add { background: #667eea; color: white; padding: 10px 20px; border-radius: 6px;
                   text-decoration: none; font-weight: 600; font-size: 14px; }
        .btn-add:hover { background: #5a6fd6; }
        .alert { padding: 14px 18px; border-radius: 6px; margin-bottom: 16px; font-size: 14px; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        table { width: 100%; border-collapse: collapse; background: white;
                border-radius: 10px; overflow: hidden; box-shadow: 0 2px 12px rgba(0,0,0,0.08); }
        thead { background: linear-gradient(135deg, #667eea, #764ba2); color: white; }
        th { padding: 14px 16px; text-align: left; font-size: 13px; font-weight: 600;
             text-transform: uppercase; letter-spacing: 0.5px; }
        td { padding: 13px 16px; border-bottom: 1px solid #eee; font-size: 14px; color: #444; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f9f9ff; }
        .actions { display: flex; gap: 8px; }
        .btn-edit { background: #28a745; color: white; padding: 5px 14px; border-radius: 4px;
                    text-decoration: none; font-size: 13px; }
        .btn-edit:hover { background: #218838; }
        .btn-delete { background: #dc3545; color: white; padding: 5px 14px; border-radius: 4px;
                      text-decoration: none; font-size: 13px; }
        .btn-delete:hover { background: #c82333; }
        .empty { text-align: center; padding: 40px; color: #999; font-size: 16px; }
    </style>
</head>
<body>
<header><h1>📚 Library Management System</h1></header>
<nav>
    <a href="/">🏠 Home</a>
    <a href="/authors" class="active">👤 Authors</a>
    <a href="/books">📖 Books</a>
</nav>
<div class="container">
    <div class="page-header">
        <h2>👤 ${pageTitle}</h2>
        <a href="/authors/add" class="btn-add">+ Add New Author</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">✅ ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">❌ ${errorMessage}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty authors}">
            <div class="empty">No authors found. Click "Add New Author" to get started.</div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Nationality</th>
                        <th>Birth Year</th>
                        <th>Email</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="author" items="${authors}" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td><strong>${author.name}</strong></td>
                            <td>${author.nationality}</td>
                            <td>${author.birthYear}</td>
                            <td>${author.email}</td>
                            <td>
                                <div class="actions">
                                    <a href="/authors/edit/${author.id}" class="btn-edit">Edit</a>
                                    <a href="/authors/delete/${author.id}" class="btn-delete"
                                       onclick="return confirm('Delete this author?')">Delete</a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
