<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Liste des utilisateurs</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<nav class="navbar" style="background:#3300ff">
  <span class="navbar-brand text-white ms-3">Gestion des utilisateurs</span>
  <a href="list" class="text-white me-3">Users</a>
</nav>
<div class="container mt-4">
  <h2 class="text-center">Liste des utilisateurs</h2>
  <a href="add" class="btn btn-success mb-3">Add New User</a>
  <table class="table table-bordered">
    <thead>
      <tr><th>ID</th><th>Name</th><th>Email</th><th>Country</th><th>Actions</th></tr>
    </thead>
    <tbody>
      <c:forEach var="u" items="${users}">
        <tr>
          <td>${u.id}</td>
          <td>${u.name}</td>
          <td>${u.email}</td>
          <td>${u.country}</td>
          <td>
            <a href="edit?id=${u.id}" class="text-primary">Edit</a> |
            <a href="delete?id=${u.id}" class="text-danger"
               onclick="return confirm('Supprimer ?')">Delete</a>
          </td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</div>

</body>
</html>