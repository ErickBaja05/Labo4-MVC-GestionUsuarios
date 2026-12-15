package clases.bdd;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {

	private static DatabaseConfig instance;

	private final String driver;
	private final String protocol;
	private final String host;
	private final String port;
	private final String databaseName;
	private final String user;
	private final String password;

	private DatabaseConfig() {
		Properties props = new Properties();
		try (InputStream input = getClass().getClassLoader().getResourceAsStream("application.properties")) {
			if (input == null) {
				throw new IllegalStateException("No se encontró el archivo application.properties en el classpath.");
			}
			props.load(input);
		} catch (IOException e) {
			throw new IllegalStateException("Error al cargar application.properties.", e);
		}

		this.driver = props.getProperty("db.driver", "org.mariadb.jdbc.Driver").trim();
		this.protocol = props.getProperty("db.protocol", "mariadb").trim();
		this.host = props.getProperty("db.host", "localhost").trim();
		this.port = props.getProperty("db.port", "3306").trim();
		this.databaseName = props.getProperty("db.name", "gestionPersonas").trim();
		this.user = props.getProperty("db.user", "user").trim();
		this.password = props.getProperty("db.password", "12345");
	}

	public static synchronized DatabaseConfig getInstance() {
		if (instance == null) {
			instance = new DatabaseConfig();
		}
		return instance;
	}

	public String getDriver() {
		return driver;
	}

	public String getProtocol() {
		return protocol;
	}

	public String getHost() {
		return host;
	}

	public String getPort() {
		return port;
	}

	public String getDatabaseName() {
		return databaseName;
	}

	public String getUser() {
		return user;
	}

	public String getPassword() {
		return password;
	}

	public String getUrl() {
		String baseUrl = String.format("jdbc:%s://%s:%s/%s", protocol, host, port, databaseName);
		if ("mysql".equalsIgnoreCase(protocol)) {
			return baseUrl + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
		}
		return baseUrl;
	}

}
