DROP DATABASE IF EXISTS servicio_tecnico_bd;
CREATE DATABASE servicio_tecnico_bd CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE servicio_tecnico_bd;

CREATE TABLE tipo_equipo (
                             id_tipo     INT         NOT NULL,
                             descripcion VARCHAR(20) NOT NULL,
                             CONSTRAINT pk_tipo_equipo PRIMARY KEY (id_tipo),
                             CONSTRAINT uq_tipo_equipo_descripcion UNIQUE (descripcion)
);

CREATE TABLE servicios (
                           id_servicio           INT         NOT NULL AUTO_INCREMENT,
                           fk_id_tipo            INT         NOT NULL,
                           marca                 VARCHAR(50) NOT NULL,
                           almacenamiento_gb     INT         NOT NULL,
                           meses_uso             INT         NOT NULL,
                           costo_servicio        INT         NOT NULL,
                           modelo                VARCHAR(50) NULL,
                           garantia_vigente      BOOLEAN     NULL,
                           tiene_tarjeta_grafica BOOLEAN     NULL,
                           CONSTRAINT pk_servicios PRIMARY KEY (id_servicio),
                           CONSTRAINT fk_servicio_tipo_equipo FOREIGN KEY (fk_id_tipo) REFERENCES tipo_equipo (id_tipo)
);

INSERT INTO tipo_equipo (id_tipo, descripcion) VALUES (1, 'Notebook');
INSERT INTO tipo_equipo (id_tipo, descripcion) VALUES (2, 'Ordenador');