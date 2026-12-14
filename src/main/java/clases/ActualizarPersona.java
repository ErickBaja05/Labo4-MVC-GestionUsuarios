package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public ActualizarPersona() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	// LLAMARLE A LA LISTA DE PERSONAS, LE MANDO A UNA VISTA, PARA QUE DESPLIEGUE ESA LISTA DE PERSONAS
		
		// EN LOS SERVLETS, COMO SON EL CONTROLADOR, SE ENCARGA DE LA LÓGICA DE CONTROL
		
		// PRIMER PASO: OBTENER LOS PARÁMETROS DE LA PETICIÓN (SI HAY)
		
		Integer id = Integer.parseInt(request.getParameter("id")); // OBTIENE TODO EN CADENA DE TEXTO
		
		
		// SEGUNDO PASO: HABLO CON EL MODELO PARA OBTENER DATOS (SI LOS NECESITO)
		
		Persona enviada = Persona.getById(id);
		
		//Persona.update(enviada); // CON ESTO LA LISTA YA ESTÁ ACTUALIZADA PERO NO AQUI, porque tengo que presentar el formulario
		
		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("actualizar.jsp").forward(request, response);
		
		
		// TERCER PASO: ENVÍO LOS DATOS A LA VISTA
		
		//ANTES PUSIMOS ESTO PORQUE, MANDAMOS A LISTAR.JSP LE ESTOY MANDANDO EL REQUEST Y RESPONSE
		
		// LISTA, NECESITA UNA LISTA DE USUARIOS, PERO NO LE MANDO POR NINGUN LADO. ME TOCA CARGARLE LOS DATOS OTRA VEZ COMO ATRIBUTO Y ESO.
				
		// ENTONCES, NO LE MANDO AL REQUEST, PORQUE ES EL SERVLET DE LISTAR QUIEN OBTIENE LA PERSONA, SOLO ACTUALIZAMOS AQUÍ.
		
		// request.getRequestDispatcher("listar.jsp").forward(request,response); 
		
		// yo llamo, NO A LA VISTA, si no AL SERVLET.
		
		//response.sendRedirect("listar");
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// OBTENER PARAMATEROS, SI LO NECESITO
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		String nombre = request.getParameter("nombre");
		
		String apellido = request.getParameter("apellido");
		
		String cedula = request.getParameter("cedula");
		
		Persona persona = new Persona(id,cedula,nombre,apellido);
		
		
		// HABLO EL MODELO PARA TRABAJAR CON LOS DATOS
		
		Persona.update(persona);
		
		// ENVIO LOS DATOS A LA VISTA
		
		
		response.sendRedirect("listar");
		
	
	}

}
