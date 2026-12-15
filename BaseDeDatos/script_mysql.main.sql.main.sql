#!/usr/bin/env kotlin

CREATE DATABASE IF NOT EXISTS servicio_tecnico_db;
USE servicio_tecnico_db;

CREATE TABLE equipos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo_equipo VARCHAR(20) NOT NULL, -- 'NOTEBOOK' o 'ORDENADOR'
            marca VARCHAR(50) NOT NULL,
    almacenamiento_gb INT NOT NULL,
    meses_uso INT NOT NULL,
    costo_servicio INT NOT NULL
);

CREATE TABLE notebooks (
    equipo_id INT PRIMARY KEY,
    modelo VARCHAR(50) NOT NULL,
    garantia_vigente BOOLEAN NOT NULL,
    FOREIGN KEY (equipo_id) REFERENCES equipos(id) ON DELETE CASCADE
);

CREATE TABLE ordenadores (
    equipo_id INT PRIMARY KEY,
    tiene_tarjeta_grafica BOOLEAN NOT NULL,
    FOREIGN KEY (equipo_id) REFERENCES equipos(id) ON DELETE CASCADE
);
