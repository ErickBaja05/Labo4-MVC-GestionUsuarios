package clases;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import clases.bdd.DatabaseConnection;

public class Persona implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;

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

	public static List<Persona> listar() {
		List<Persona> personas = new ArrayList<>();
		String sql = "SELECT id, cedula, nombre, apellido FROM personas ORDER BY id ASC";

		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement stmt = conn.prepareStatement(sql);
					ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Persona persona = new Persona(
							rs.getInt("id"),
							rs.getString("cedula"),
							rs.getString("nombre"),
							rs.getString("apellido")
					);
					personas.add(persona);
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al listar personas: " + e.getMessage());
			e.printStackTrace();
		}

		return personas;
	}

	public static Persona getById(Integer id) {
		if (id == null || id <= 0) {
			return null;
		}
		String sql = "SELECT id, cedula, nombre, apellido FROM personas WHERE id = ?";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setInt(1, id);
				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						return new Persona(
								rs.getInt("id"),
								rs.getString("cedula"),
								rs.getString("nombre"),
								rs.getString("apellido"));
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void update(Persona p) {
		if (p == null || p.getId() == null || p.getId() <= 0
				|| p.getCedula() == null || p.getNombre() == null || p.getApellido() == null) {
			return;
		}
		String cedula = p.getCedula().trim();
		String nombre = p.getNombre().trim();
		String apellido = p.getApellido().trim();
		if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
				|| !cedula.matches("\\d{1,10}") || nombre.length() > 100 || apellido.length() > 100) {
			return;
		}
		String sql = "UPDATE personas SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setString(1, cedula);
				ps.setString(2, nombre);
				ps.setString(3, apellido);
				ps.setInt(4, p.getId());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static boolean create(Persona p) {
		if (p == null || p.getCedula() == null || p.getNombre() == null || p.getApellido() == null) {
			return false;
		}
		String cedula = p.getCedula().trim();
		String nombre = p.getNombre().trim();
		String apellido = p.getApellido().trim();
		if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
				|| !cedula.matches("\\d{1,10}") || nombre.length() > 100 || apellido.length() > 100) {
			return false;
		}

		String sql = "INSERT INTO personas (cedula, nombre, apellido) VALUES (?, ?, ?)";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setString(1, cedula);
				ps.setString(2, nombre);
				ps.setString(3, apellido);
				return ps.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean deleteById(Integer id) {
		if (id == null || id <= 0) {
			return false;
		}

		String sql = "DELETE FROM personas WHERE id = ?";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement stmt = conn.prepareStatement(sql)) {
				stmt.setInt(1, id);
				return stmt.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

}
