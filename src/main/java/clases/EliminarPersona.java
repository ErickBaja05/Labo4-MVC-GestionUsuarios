package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Integer id = parseId(request.getParameter("id"));
		if (id == null) {
			request.setAttribute("error", "El identificador proporcionado no es válido.");
			request.getRequestDispatcher("eliminar.jsp").forward(request, response);
			return;
		}

		Persona persona = Persona.getById(id);
		if (persona == null) {
			request.setAttribute("error", "No se encontró la persona solicitada.");
		} else {
			request.setAttribute("persona", persona);
		}

		request.getRequestDispatcher("eliminar.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Integer id = parseId(request.getParameter("id"));
		if (id == null) {
			request.setAttribute("error", "El identificador proporcionado no es válido.");
			request.getRequestDispatcher("eliminar.jsp").forward(request, response);
			return;
		}

		boolean eliminado = Persona.deleteById(id);
		if (!eliminado) {
			request.setAttribute("error", "No se pudo eliminar la persona o el registro ya no existe.");
			request.getRequestDispatcher("eliminar.jsp").forward(request, response);
			return;
		}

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

}
