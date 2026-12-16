CREATE DATABASE IF NOT EXISTS gestionPersonas
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE gestionPersonas;

CREATE TABLE IF NOT EXISTS personas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  cedula VARCHAR(10) NOT NULL UNIQUE,
  nombre VARCHAR(100) NOT NULL,
  apellido VARCHAR(100) NOT NULL
);

ALTER TABLE personas MODIFY COLUMN cedula VARCHAR(10) NOT NULL;

CREATE USER IF NOT EXISTS 'user'@'localhost' IDENTIFIED BY '12345';
ALTER USER 'user'@'localhost' IDENTIFIED BY '12345';
GRANT ALL PRIVILEGES ON gestionPersonas.* TO 'user'@'localhost';
FLUSH PRIVILEGES;

INSERT INTO personas (cedula, nombre, apellido) VALUES
  ('1752669832', 'Juan', 'Perez'),
  ('1752669833', 'Pedro', 'Londoño'),
  ('1752669834', 'Maria', 'Jujan');
