
-- =====================================================
-- PROYECTO: PASITOS PELUDOS
-- Base de datos MySQL
-- =====================================================

CREATE DATABASE IF NOT EXISTS pasitos_peludos;

USE pasitos_peludos;

-- Tabla clientes
CREATE TABLE IF NOT EXISTS clientes (
                                        id_cliente INT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    correo VARCHAR(100) UNIQUE,
    direccion VARCHAR(200)
    );

-- Tabla mascotas
CREATE TABLE IF NOT EXISTS mascotas (
                                        id_mascota INT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(50) NOT NULL,
    raza VARCHAR(50),
    edad INT,
    tamano VARCHAR(20),
    id_cliente INT NOT NULL,

    FOREIGN KEY (id_cliente)
    REFERENCES clientes(id_cliente)
    );

-- Tabla paseadores
CREATE TABLE IF NOT EXISTS paseadores (
                                          id_paseador INT AUTO_INCREMENT PRIMARY KEY,
                                          nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(15),
    correo VARCHAR(100),
    disponible BOOLEAN DEFAULT TRUE
    );

-- Tabla paseos
CREATE TABLE IF NOT EXISTS paseos (
                                      id_paseo INT AUTO_INCREMENT PRIMARY KEY,
                                      id_mascota INT NOT NULL,
                                      id_paseador INT NOT NULL,
                                      fecha_hora DATETIME NOT NULL,
                                      duracion INT NOT NULL,
                                      tipo_paseo VARCHAR(20) DEFAULT 'Individual',
    descuento BOOLEAN DEFAULT FALSE,
    precio DECIMAL(10,2) NOT NULL,
    estado VARCHAR(20) DEFAULT 'Pendiente',

    FOREIGN KEY (id_mascota)
    REFERENCES mascotas(id_mascota),

    FOREIGN KEY (id_paseador)
    REFERENCES paseadores(id_paseador)
    );
