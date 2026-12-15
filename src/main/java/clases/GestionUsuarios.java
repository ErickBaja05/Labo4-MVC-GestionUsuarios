package clases;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listar")

// http://localhost:8080/GestionUsuarios/listar

public class GestionUsuarios extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// LLAMARLE A LA LISTA DE PERSONAS, LE MANDO A UNA VISTA, PARA QUE DESPLIEGUE ESA LISTA DE PERSONAS
		
		// EN LOS SERVLETS, COMO SON EL CONTROLADOR, SE ENCARGA DE LA LÓGICA DE CONTROL
		
		// PRIMER PASO: OBTENER LOS PARÁMETROS DE LA PETICIÓN (SI HAY)
		
		// SEGUNDO PASO: HABLO CON EL MODELO PARA OBTENER DATOS (SI LOS NECESITO)
		
		List<Persona> personas = Persona.listar();

		// TERCER PASO: ENVÍO LOS DATOS A LA VISTA
		request.setAttribute("personas", personas);
		request.getRequestDispatcher("listar.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	
	
	

}
