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
	private static final String CEDULA_REGEX = "\\d{1,10}";
	private static final String NOMBRE_REGEX = "[\\p{L}]+(\\s+[\\p{L}]+)*";
	private static final int MAX_TEXT_LENGTH = 100;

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

	public Persona(String cedula, String nombre, String apellido) {
		super();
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

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}

	public static String limpiarTexto(String valor) {
		return valor == null ? "" : valor.trim().replaceAll("\\s+", " ");
	}

	public static String capitalizarTexto(String valor) {
		String limpio = limpiarTexto(valor);
		if (limpio.isEmpty()) {
			return "";
		}
		String[] palabras = limpio.split(" ");
		StringBuilder resultado = new StringBuilder();
		for (int i = 0; i < palabras.length; i++) {
			if (i > 0) {
				resultado.append(' ');
			}
			String palabra = palabras[i];
			resultado.append(Character.toUpperCase(palabra.charAt(0)));
			if (palabra.length() > 1) {
				resultado.append(palabra.substring(1).toLowerCase());
			}
		}
		return resultado.toString();
	}

	public static Integer parsearId(String rawId) {
		if (rawId == null || rawId.isBlank()) {
			return null;
		}
		try {
			int parsedId = Integer.parseInt(rawId.trim());
			return parsedId > 0 ? parsedId : null;
		} catch (NumberFormatException e) {
			return null;
		}
	}

	public static String validarDatos(Persona p) {
		if (p == null) {
			return "Los datos de la persona son obligatorios.";
		}

		String cedulaLimpia = limpiarTexto(p.getCedula());
		String nombreLimpio = limpiarTexto(p.getNombre());
		String apellidoLimpio = limpiarTexto(p.getApellido());

		if (cedulaLimpia.isEmpty() || nombreLimpio.isEmpty() || apellidoLimpio.isEmpty()) {
			return "Todos los campos (cédula, nombre y apellido) son obligatorios.";
		}
		if (!cedulaLimpia.matches(CEDULA_REGEX)) {
			return "La cédula debe contener solo números y tener máximo 10 dígitos.";
		}
		if (nombreLimpio.length() > MAX_TEXT_LENGTH || apellidoLimpio.length() > MAX_TEXT_LENGTH) {
			return "El nombre y el apellido no pueden superar los 100 caracteres.";
		}
		if (!nombreLimpio.matches(NOMBRE_REGEX) || !apellidoLimpio.matches(NOMBRE_REGEX)) {
			return "El nombre y el apellido solo deben contener letras y espacios.";
		}
		if (existeCedula(cedulaLimpia, p.getId())) {
			return "Ya existe una persona registrada con la cédula " + cedulaLimpia + ".";
		}
		if (existeNombreCompleto(nombreLimpio, apellidoLimpio, p.getId())) {
			return "Ya existe una persona registrada con ese nombre y apellido.";
		}
		return null;
	}

	private static boolean existeRegistro(String whereClause, Integer excludeId, String... params) {
		StringBuilder sql = new StringBuilder("SELECT 1 FROM personas WHERE ").append(whereClause);
		if (excludeId != null && excludeId > 0) {
			sql.append(" AND id <> ?");
		}
		sql.append(" LIMIT 1");

		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
				int index = 1;
				for (String param : params) {
					ps.setString(index++, param);
				}
				if (excludeId != null && excludeId > 0) {
					ps.setInt(index, excludeId);
				}
				try (ResultSet rs = ps.executeQuery()) {
					return rs.next();
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean existeCedula(String cedula, Integer excludeId) {
		String cedulaLimpia = limpiarTexto(cedula);
		if (cedulaLimpia.isEmpty()) {
			return false;
		}
		return existeRegistro("cedula = ?", excludeId, cedulaLimpia);
	}

	public static boolean existeNombreCompleto(String nombre, String apellido, Integer excludeId) {
		String nombreLimpio = limpiarTexto(nombre);
		String apellidoLimpio = limpiarTexto(apellido);
		if (nombreLimpio.isEmpty() || apellidoLimpio.isEmpty()) {
			return false;
		}
		return existeRegistro(
				"LOWER(TRIM(nombre)) = LOWER(?) AND LOWER(TRIM(apellido)) = LOWER(?)",
				excludeId,
				nombreLimpio,
				apellidoLimpio);
	}

	private static Persona mapResultSet(ResultSet rs) throws SQLException {
		return new Persona(
				rs.getInt("id"),
				rs.getString("cedula"),
				rs.getString("nombre"),
				rs.getString("apellido"));
	}

	public static List<Persona> listar() {
		List<Persona> personas = new ArrayList<>();
		String sql = "SELECT id, cedula, nombre, apellido FROM personas ORDER BY id ASC";

		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement stmt = conn.prepareStatement(sql);
					ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					personas.add(mapResultSet(rs));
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
						return mapResultSet(rs);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static boolean update(Persona p) {
		if (p == null || p.getId() == null || p.getId() <= 0 || validarDatos(p) != null) {
			return false;
		}

		String sql = "UPDATE personas SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setString(1, limpiarTexto(p.getCedula()));
				ps.setString(2, capitalizarTexto(p.getNombre()));
				ps.setString(3, capitalizarTexto(p.getApellido()));
				ps.setInt(4, p.getId());
				return ps.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean create(Persona p) {
		if (validarDatos(p) != null) {
			return false;
		}

		String sql = "INSERT INTO personas (cedula, nombre, apellido) VALUES (?, ?, ?)";
		try {
			Connection conn = DatabaseConnection.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(sql)) {
				ps.setString(1, limpiarTexto(p.getCedula()));
				ps.setString(2, capitalizarTexto(p.getNombre()));
				ps.setString(3, capitalizarTexto(p.getApellido()));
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