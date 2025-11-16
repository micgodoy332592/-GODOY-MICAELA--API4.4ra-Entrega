CREATE DATABASE IF NOT EXISTS vivero_db;
USE vivero_db;

CREATE TABLE IF NOT EXISTS producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL
);

INSERT INTO producto (nombre, precio, stock) VALUES
('Suculenta Jade', 3500, 20),
('Potus Trepador', 4200, 15),
('Cactus San Pedro', 3800, 12),
('Helecho Boston', 5000, 10);
