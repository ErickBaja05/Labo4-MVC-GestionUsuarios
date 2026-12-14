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

	public EliminarPersona() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Integer id = Integer.parseInt(request.getParameter("id")); // OBTIENE TODO EN CADENA DE TEXTO

		// SEGUNDO PASO: HABLO CON EL MODELO PARA OBTENER DATOS (SI LOS NECESITO)

		Persona enviada = Persona.getById(id);

		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("eliminar.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer id = Integer.parseInt(request.getParameter("id"));

		Persona.deleteById(id);

		// ENVIO LOS DATOS A LA VISTA
		response.sendRedirect("listar");

	}

}
