<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de Usuarios - Actualizar</title>
</head>
<body>

	<h1>Gestión de Usuarios - Actualizar</h1>

	<c:if test="${not empty error}">
		<p class="error" style="color: red;"><c:out value="${error}" /></p>
	</c:if>

	<form method="POST" action="ActualizarPersona">
		<div>
			<label for="id">Id:</label>
			<input type="text" id="id" name="id" value="<c:out value='${persona.id}' />" readonly>
		</div>
		<br>

		<div>
			<label for="cedula">Cédula:</label>
			<input type="text" id="cedula" name="cedula" value="<c:out value='${persona.cedula}' />" maxlength="10" pattern="[0-9]{1,10}" inputmode="numeric" title="La cédula debe contener solo números (máximo 10 dígitos)." required>
		</div>
		<br>

		<div>
			<label for="nombre">Nombre:</label>
			<input type="text" id="nombre" name="nombre" value="<c:out value='${persona.nombre}' />" maxlength="100" required>
		</div>
		<br>

		<div>
			<label for="apellido">Apellido:</label>
			<input type="text" id="apellido" name="apellido" value="<c:out value='${persona.apellido}' />" maxlength="100" required>
		</div>
		<br>

		<div>
			<input type="submit" value="Guardar">
			<a href="listar">Volver al listado</a>
		</div>
	</form>

</body>
</html>
