<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Eliminar Persona - Gestión de Usuarios</title>
<link rel="stylesheet" href="css/styles.css">
</head>
<body>

	<main class="container">
		<section class="card">
			<header class="page-header">
				<span class="badge badge-danger">Eliminar registro</span>
				<h1>Gestión de Usuarios - Eliminar</h1>
			</header>

			<c:choose>
				<c:when test="${not empty persona}">
					<section class="detail-box" aria-labelledby="detalle-persona">
						<h2 id="detalle-persona">Datos de la persona</h2>
						<dl class="detail-list">
							<dt>Id</dt>
							<dd><c:out value="${persona.id}" /></dd>

							<dt>Cédula</dt>
							<dd><c:out value="${persona.cedula}" /></dd>

							<dt>Nombre</dt>
							<dd><c:out value="${persona.nombre}" /></dd>

							<dt>Apellido</dt>
							<dd><c:out value="${persona.apellido}" /></dd>
						</dl>
					</section>

					<div class="alert alert-warning" aria-labelledby="confirmacion-titulo">
						<p id="confirmacion-titulo">¿Estás seguro de que deseas eliminar a esta persona?</p>
					</div>

					<form method="post" action="EliminarPersona" class="form-actions">
						<input type="hidden" name="id" value="${persona.id}">
						<button type="submit" class="btn btn-danger">Confirmar eliminación</button>
						<a href="listar" class="btn btn-secondary">Volver al listado</a>
					</form>
				</c:when>

				<c:otherwise>
					<div class="alert alert-error" role="alert">
						<p><c:out value="${not empty error ? error : 'No se encontró la persona solicitada.'}" /></p>
					</div>
					<nav class="form-actions" aria-label="Navegación">
						<a href="listar" class="btn btn-secondary">Volver al listado</a>
					</nav>
				</c:otherwise>
			</c:choose>
		</section>
	</main>

</body>
</html>
