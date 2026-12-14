package clases;

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

public class Persona implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;

	private static List<Persona> personas = null; // Base de datos en memoria

	public Persona() {

	}

	public Persona(Integer id, String cedula, String nombre, String apellido) {
		super();
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public Persona(String cedula, String nombre, String apellido) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}

	// Operaciones CRUD sobre Persona

	// métodos staticos para acceder directamente

	public static List<Persona> listar() {

		if (personas == null) {
			personas = new ArrayList<Persona>();
			personas.add(new Persona(1, "1752669832", "Juan", "Perez"));
			personas.add(new Persona(2, "1752669832", "Pedro", "Londoño"));
			personas.add(new Persona(3, "1752669832", "Maria", "JUjan"));

		}
		return personas;
	}

	public static Persona getById(Integer id) {

		for (Persona p : listar()) {
			if (p.getId() == id) {
				return p;
			}

		}
		return null;
	}

	public static void update(Persona p) {

		Persona p1 = getById(p.getId());

		if (p1 != null) {
			p1.setNombre(p.getNombre());
			p1.setCedula(p.getCedula());
			p1.setApellido(p.getApellido());

		}

	}

	public static void create(Persona p) {

	}

	public static void deleteById(Integer id) {

		Persona p1 = getById(id);

		if (p1 != null) {
			personas.remove(p1);
		}

	}

}
