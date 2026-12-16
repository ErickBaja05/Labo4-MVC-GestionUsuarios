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

		String cedula = Persona.limpiarTexto(request.getParameter("cedula"));
		String nombre = Persona.capitalizarTexto(request.getParameter("nombre"));
		String apellido = Persona.capitalizarTexto(request.getParameter("apellido"));

		Persona persona = new Persona(cedula, nombre, apellido);

		String error = Persona.validarDatos(persona);
		if (error != null) {
			request.setAttribute("error", error);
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

}