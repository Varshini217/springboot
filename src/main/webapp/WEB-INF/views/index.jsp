<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management System</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f0f4f8; }
        header { background: linear-gradient(135deg, #1a1a2e, #16213e); color: white; padding: 20px 40px; }
        header h1 { font-size: 28px; letter-spacing: 1px; }
        header p { color: #aaa; margin-top: 4px; }
        nav { background: #0f3460; padding: 12px 40px; display: flex; gap: 20px; }
        nav a { color: #e0e0e0; text-decoration: none; font-size: 14px; padding: 6px 14px;
                 border-radius: 4px; transition: background 0.2s; }
        nav a:hover { background: rgba(255,255,255,0.15); color: white; }
        .hero { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                color: white; padding: 60px 40px; text-align: center; }
        .hero h2 { font-size: 36px; margin-bottom: 12px; }
        .hero p { font-size: 18px; opacity: 0.9; margin-bottom: 30px; }
        .hero-btns { display: flex; gap: 16px; justify-content: center; }
        .btn { display: inline-block; padding: 12px 28px; border-radius: 6px;
               text-decoration: none; font-weight: 600; font-size: 15px; transition: all 0.2s; }
        .btn-white { background: white; color: #764ba2; }
        .btn-white:hover { background: #f0f0f0; transform: translateY(-2px); }
        .btn-outline { border: 2px solid white; color: white; }
        .btn-outline:hover { background: white; color: #764ba2; transform: translateY(-2px); }
        .cards { display: flex; gap: 24px; padding: 40px; justify-content: center; flex-wrap: wrap; }
        .card { background: white; border-radius: 12px; padding: 30px; width: 280px;
                box-shadow: 0 4px 15px rgba(0,0,0,0.1); text-align: center; transition: transform 0.2s; }
        .card:hover { transform: translateY(-5px); }
        .card-icon { font-size: 48px; margin-bottom: 16px; }
        .card h3 { font-size: 20px; color: #333; margin-bottom: 8px; }
        .card p { color: #666; font-size: 14px; line-height: 1.5; margin-bottom: 20px; }
        .card a { background: #667eea; color: white; padding: 10px 20px;
                  border-radius: 6px; text-decoration: none; font-size: 14px; font-weight: 600; }
        .card a:hover { background: #5a6fd6; }
        footer { text-align: center; padding: 20px; background: #1a1a2e; color: #aaa; font-size: 13px; }
    </style>
</head>
<body>
<header>
    <h1>📚 Library Management System</h1>
    <p>Spring Boot + JPA + JSP</p>
</header>
<nav>
    <a href="/">🏠 Home</a>
    <a href="/authors">👤 Authors</a>
    <a href="/books">📖 Books</a>
</nav>
<div class="hero">
    <h2>Manage Your Library</h2>
    <p>Add, view, and update Books and Authors with ease.</p>
    <div class="hero-btns">
        <a href="/authors" class="btn btn-white">View Authors</a>
        <a href="/books" class="btn btn-outline">View Books</a>
    </div>
</div>
<div class="cards">
    <div class="card">
        <div class="card-icon">👤</div>
        <h3>Authors</h3>
        <p>Manage author profiles including name, nationality, birth year, and email.</p>
        <a href="/authors">Go to Authors</a>
    </div>
    <div class="card">
        <div class="card-icon">📖</div>
        <h3>Books</h3>
        <p>Manage books with title, genre, year published, price, and linked author.</p>
        <a href="/books">Go to Books</a>
    </div>
    <div class="card">
        <div class="card-icon">🔗</div>
        <h3>H2 Database Console</h3>
        <p>View the database tables and run SQL queries directly in the browser.</p>
        <a href="/h2-console" target="_blank">Open Console</a>
    </div>
</div>
<footer>
    <p>Library Management System &mdash; Spring Boot Assignment</p>
</footer>
</body>
</html>
