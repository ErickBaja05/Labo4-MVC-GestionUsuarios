package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ActualizarPersona() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// EN LOS SERVLETS, COMO SON EL CONTROLADOR, SE ENCARGA DE LA LÓGICA DE CONTROL

		// PRIMER PASO: OBTENER LOS PARÁMETROS DE LA PETICIÓN (SI HAY)
		Integer id = Persona.parsearId(request.getParameter("id")); // OBTIENE TODO EN CADENA DE TEXTO
		if (id == null) {
			response.sendRedirect("listar");
			return;
		}

		// SEGUNDO PASO: HABLO CON EL MODELO PARA OBTENER DATOS (SI LOS NECESITO)
		Persona enviada = Persona.getById(id);
		if (enviada == null) {
			response.sendRedirect("listar");
			return;
		}

		// TERCER PASO: ENVÍO LOS DATOS A LA VISTA
		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("actualizar.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		// OBTENER PARAMETROS, SI LO NECESITO
		Integer id = Persona.parsearId(request.getParameter("id"));
		if (id == null) {
			response.sendRedirect("listar");
			return;
		}

		String cedula = Persona.limpiarTexto(request.getParameter("cedula"));
		String nombre = Persona.capitalizarTexto(request.getParameter("nombre"));
		String apellido = Persona.capitalizarTexto(request.getParameter("apellido"));

		Persona persona = new Persona(id, cedula, nombre, apellido);

		String error = Persona.validarDatos(persona);
		if (error != null) {
			request.setAttribute("error", error);
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			return;
		}

		// HABLO EL MODELO PARA TRABAJAR CON LOS DATOS
		boolean actualizado = Persona.update(persona);
		if (!actualizado) {
			request.setAttribute("error", "No se pudo actualizar la persona o el registro ya no existe.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			return;
		}

		// ENVIO LOS DATOS A LA VISTA
		response.sendRedirect("listar");
	}

}