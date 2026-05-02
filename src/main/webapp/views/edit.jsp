<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editer Utilisateur</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
</head>
<body>
<nav class="navbar" style="background:#3300ff">
  <span class="navbar-brand text-white ms-3">Gestion des utilisateurs</span>
</nav>
<div class="container mt-4" style="max-width:600px">
  <h3>Editer Utilisateur</h3>
  <form action="edit" method="post">
    <input type="hidden" name="id" value="${user.id}">
    <div class="mb-3">
      <label>User Name</label>
      <input type="text" name="name" class="form-control" value="${user.name}">
    </div>
    <div class="mb-3">
      <label>User Email</label>
      <input type="email" name="email" class="form-control" value="${user.email}">
    </div>
    <div class="mb-3">
      <label>User Country</label>
      <input type="text" name="country" class="form-control" value="${user.country}">
    </div>
    <button type="submit" class="btn btn-success">Save</button>
  </form>
</div>

</body>
</html>