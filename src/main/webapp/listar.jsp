<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Gestión de Usuarios - Listar</title>
<link rel="stylesheet" href="css/styles.css">
</head>
<body>
	<main class="container">
		<section class="card">
			<h1>Gestión de Usuarios - Listar</h1>

			<p>
				<a href="index.html">Regresar al inicio</a> |
				<a href="CrearPersona">Nueva Persona</a>
			</p>

			<table>
				<thead>
					<tr>
						<th>Id</th>
						<th>Cédula</th>
						<th>Nombre</th>
						<th>Apellido</th>
						<th>Acciones</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${empty personas}">
							<tr>
								<td colspan="5">No hay personas registradas.</td>
							</tr>
						</c:when>
						<c:otherwise>
							<c:forEach items="${personas}" var="p">
								<tr>
									<td><c:out value="${p.id}" /></td>
									<td><c:out value="${p.cedula}" /></td>
									<td><c:out value="${p.nombre}" /></td>
									<td><c:out value="${p.apellido}" /></td>
									<!-- LE TENGO QUE LLAMAR AL SERVLET -->
									<td>
										<a href="ActualizarPersona?id=${p.id}">Editar</a> |
										<a href="EliminarPersona?id=${p.id}">Eliminar</a>
									</td>
								</tr>
							</c:forEach>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</section>
	</main>
</body>
</html>