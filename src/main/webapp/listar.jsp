<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>Gestión de Usuarios - Listar</h1>

	<a href="index.html">Regresar al inicio</a> |
	<a href = "#">Nueva Persona</a>

	<table>

		<thead>
			<tr>
				<td>Id</td>
				<td>Cedula</td>
				<td>Nombre</td>
				<td>Apellido</td>
				<td>Acciones</td>
			</tr>

		</thead>
		<tbody>

			<c:forEach items="${personas}" var="p">
				<tr>
					<td>${p.getId()}</td>
					<td>${p.getCedula()}</td>
					<td>${p.getNombre()}</td>
					<td>${p.getApellido()}</td>
					<!--  LE TENGO QUE LLAMAR AL SERVLET -->
					<td><a href = "ActualizarPersona?id=${p.id }">Editar</a> | <a href = "EliminarPersona?id=${p.id}"> Eliminar</a></td>
				</tr>

			</c:forEach>


		</tbody>

	</table>

</body>
</html>