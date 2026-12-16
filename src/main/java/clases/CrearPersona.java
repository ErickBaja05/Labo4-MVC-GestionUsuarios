package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/CrearPersona")
public class CrearPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("crear.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		String cedula = trimParam(request.getParameter("cedula"));
		String nombre = trimParam(request.getParameter("nombre"));
		String apellido = trimParam(request.getParameter("apellido"));

		Persona persona = new Persona(cedula, nombre, apellido);

		if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
			request.setAttribute("error", "Todos los campos (cédula, nombre y apellido) son obligatorios.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		if (cedula.length() > 20 || nombre.length() > 100 || apellido.length() > 100) {
			request.setAttribute("error", "Uno o más campos superan la longitud máxima permitida.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		boolean creado = Persona.create(persona);
		if (!creado) {
			request.setAttribute("error", "No se pudo registrar la persona en la base de datos.");
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		response.sendRedirect("listar");
	}

	private String trimParam(String value) {
		return value == null ? "" : value.trim();
	}

}
