<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Gestión de Usuarios - Eliminar</h1>



	<form method = "POST" action = "EliminarPersona">

		<!--  name es el nombre del parámtero que se va a enviar hacia el servlet -->
		<label for="id">Id:</label> <input type="text" id="id" name="id"
			value="${persona.id }" readonly> <br>
		<br> <label for="cedula">Cedula:</label> <input type="text" readonly
			id="cedula" name="cedula" value="${persona.cedula }"> <br>
		<br> <label for="nombre">Nombre</label> <input type="text" readonly
			id="nombre" name="nombre" value="${persona.nombre }"> <br>
		<br> <label for="apellido">Apellido</label> <input type="text" readonly
			id="apellido" name="apellido" value="${persona.apellido }"> <br>
		
		<p> ¿Estás seguro de que deseas eliminar a esta persona? </p> <br>
		<input type="submit" value="Confirmar Eliminación"> <br>
		

	</form>
	
	

</body>
</html>