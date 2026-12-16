package clases.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

	private static DatabaseConnection instance;
	private Connection connection;

	private DatabaseConnection() throws SQLException {
		DatabaseConfig config = DatabaseConfig.getInstance();
		try {
			Class.forName(config.getDriver());
			this.connection = DriverManager.getConnection(
					config.getUrl(),
					config.getUser(),
					config.getPassword()
			);
		} catch (ClassNotFoundException e) {
			throw new SQLException("No se encontró el driver JDBC: " + config.getDriver(), e);
		}
	}

	public static synchronized DatabaseConnection getInstance() throws SQLException {
		if (instance == null || instance.getConnection() == null
				|| instance.getConnection().isClosed()
				|| !instance.getConnection().isValid(2)) {
			instance = new DatabaseConnection();
		}
		return instance;
	}

	public Connection getConnection() {
		return connection;
	}

	public void closeConnection() throws SQLException {
		if (connection != null && !connection.isClosed()) {
			connection.close();
		}
	}

}