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
		Integer id = parseId(request.getParameter("id")); // OBTIENE TODO EN CADENA DE TEXTO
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
		Integer id = parseId(request.getParameter("id"));
		if (id == null) {
			response.sendRedirect("listar");
			return;
		}

		String cedula = trimParam(request.getParameter("cedula"));
		String nombre = trimParam(request.getParameter("nombre"));
		String apellido = trimParam(request.getParameter("apellido"));

		Persona persona = new Persona(id, cedula, nombre, apellido);

		if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
			request.setAttribute("error", "Todos los campos (cédula, nombre y apellido) son obligatorios.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			return;
		}

		if (!cedula.matches("\\d{1,10}")) {
			request.setAttribute("error", "La cédula debe contener solo números y tener máximo 10 dígitos.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			return;
		}

		if (nombre.length() > 100 || apellido.length() > 100) {
			request.setAttribute("error", "El nombre y el apellido no pueden superar los 100 caracteres.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			return;
		}

		// HABLO EL MODELO PARA TRABAJAR CON LOS DATOS
		Persona.update(persona);

		// ENVIO LOS DATOS A LA VISTA
		response.sendRedirect("listar");
	}

	private Integer parseId(String rawId) {
		if (rawId == null || rawId.isBlank()) {
			return null;
		}
		try {
			int id = Integer.parseInt(rawId.trim());
			return id > 0 ? id : null;
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private String trimParam(String value) {
		return value == null ? "" : value.trim();
	}
}
