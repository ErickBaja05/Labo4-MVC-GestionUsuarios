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
	<main class="container container-wide">
		<section class="card">
			<header class="page-header">
				<span class="badge">Listado general</span>
				<h1>Gestión de Usuarios - Listar</h1>
				<p class="subtitle">Consulta, registra, edita o elimina personas registradas en el sistema.</p>
			</header>

			<nav class="toolbar" aria-label="Acciones del listado">
				<a href="index.html" class="btn btn-secondary">Regresar al inicio</a>
				<a href="CrearPersona" class="btn btn-primary">+ Nueva Persona</a>
			</nav>

			<div class="table-responsive">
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
									<td colspan="5" class="empty-state">No hay personas registradas.</td>
								</tr>
							</c:when>
							<c:otherwise>
								<c:forEach items="${personas}" var="p">
									<tr>
										<td data-label="Id"><c:out value="${p.id}" /></td>
										<td data-label="Cédula"><c:out value="${p.cedula}" /></td>
										<td data-label="Nombre"><c:out value="${p.nombre}" /></td>
										<td data-label="Apellido"><c:out value="${p.apellido}" /></td>
										<td data-label="Acciones" class="cell-actions">
											<div class="table-actions">
												<a href="ActualizarPersona?id=${p.id}" class="action-link action-edit">Editar</a>
												<a href="EliminarPersona?id=${p.id}" class="action-link action-delete">Eliminar</a>
											</div>
										</td>
									</tr>
								</c:forEach>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>
		</section>
	</main>
</body>
</html>
