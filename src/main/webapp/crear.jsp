<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Gestión de Usuarios - Crear</title>
<link rel="stylesheet" href="css/styles.css">
</head>
<body>

	<main class="container">
		<section class="card" aria-labelledby="form-crear-titulo">
			<header class="page-header">
				<span class="badge">Nuevo registro</span>
				<h1 id="form-crear-titulo">Gestión de Usuarios - Crear</h1>
				<p class="subtitle">Completa los datos para registrar una nueva persona.</p>
			</header>

			<c:if test="${not empty error}">
				<div class="alert alert-error" role="alert">
					<c:out value="${error}" />
				</div>
			</c:if>

			<form method="post" action="CrearPersona" class="form-grid">
				<div class="form-group">
					<label for="cedula">Cédula</label>
					<input type="text" id="cedula" name="cedula" value="<c:out value='${persona.cedula}' />" maxlength="10" pattern="[0-9]{1,10}" inputmode="numeric" title="La cédula debe contener solo números (máximo 10 dígitos)." required>
					<small class="field-hint">Solo números, máximo 10 dígitos.</small>
				</div>

				<div class="form-group">
					<label for="nombre">Nombre</label>
					<input type="text" id="nombre" name="nombre" value="<c:out value='${persona.nombre}' />" maxlength="100" pattern="[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+(\s+[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+)*" title="Solo se permiten letras y espacios." required>
				</div>

				<div class="form-group">
					<label for="apellido">Apellido</label>
					<input type="text" id="apellido" name="apellido" value="<c:out value='${persona.apellido}' />" maxlength="100" pattern="[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+(\s+[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+)*" title="Solo se permiten letras y espacios." required>
				</div>

				<div class="form-actions">
					<button type="submit" class="btn btn-primary">Guardar</button>
					<a href="listar" class="btn btn-secondary">Volver al listado</a>
				</div>
			</form>
		</section>
	</main>

</body>
</html>
