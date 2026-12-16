<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Eliminar Persona - Gestión de Usuarios</title>
</head>
<body>

	<header>
		<h1>Gestión de Usuarios - Eliminar</h1>
	</header>

	<main>
		<c:choose>
			<c:when test="${not empty persona}">
				<section aria-labelledby="detalle-persona">
					<h2 id="detalle-persona">Datos de la persona</h2>
					<dl>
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

				<section aria-labelledby="confirmacion-titulo">
					<p id="confirmacion-titulo">¿Estás seguro de que deseas eliminar a esta persona?</p>
					<form method="post" action="EliminarPersona">
						<input type="hidden" name="id" value="${persona.id}">
						<button type="submit">Confirmar eliminación</button>
						<a href="listar">Volver al listado</a>
					</form>
				</section>
			</c:when>

			<c:otherwise>
				<section role="alert">
					<p><c:out value="${not empty error ? error : 'No se encontró la persona solicitada.'}" /></p>
					<nav aria-label="Navegación">
						<a href="listar">Volver al listado</a>
					</nav>
				</section>
			</c:otherwise>
		</c:choose>
	</main>

</body>
</html>
