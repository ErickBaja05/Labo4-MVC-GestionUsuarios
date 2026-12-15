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
		Integer id = parseId(request.getParameter("id"));
		if (id == null) {
			response.sendRedirect("listar");
			return;
		}

		Persona enviada = Persona.getById(id);
		if (enviada == null) {
			response.sendRedirect("listar");
			return;
		}

		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("actualizar.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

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

		Persona.update(persona);
		response.sendRedirect("listar");
	}

	private Integer parseId(String rawId) {
		if (rawId == null || rawId.isBlank()) {
			return null;
		}
		try {
			return Integer.parseInt(rawId.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private String trimParam(String value) {
		return value == null ? "" : value.trim();
	}
}
