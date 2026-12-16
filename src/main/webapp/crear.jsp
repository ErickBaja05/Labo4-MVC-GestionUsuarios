<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Crear Persona - Gestión de Usuarios</title>
</head>
<body>

	<header>
		<h1>Gestión de Usuarios - Crear</h1>
	</header>

	<main>
		<section aria-labelledby="form-crear-titulo">
			<h2 id="form-crear-titulo">Nueva persona</h2>

			<c:if test="${not empty error}">
				<p role="alert"><c:out value="${error}" /></p>
			</c:if>

			<form method="post" action="CrearPersona">
				<div>
					<label for="cedula">Cédula:</label>
					<input type="text" id="cedula" name="cedula" value="<c:out value='${persona.cedula}' />" maxlength="10" pattern="[0-9]{1,10}" inputmode="numeric" title="La cédula debe contener solo números (máximo 10 dígitos)." required>
				</div>

				<div>
					<label for="nombre">Nombre:</label>
					<input type="text" id="nombre" name="nombre" value="<c:out value='${persona.nombre}' />" maxlength="100" required>
				</div>

				<div>
					<label for="apellido">Apellido:</label>
					<input type="text" id="apellido" name="apellido" value="<c:out value='${persona.apellido}' />" maxlength="100" required>
				</div>

				<div>
					<button type="submit">Guardar</button>
					<a href="listar">Volver al listado</a>
				</div>
			</form>
		</section>
	</main>

</body>
</html>
