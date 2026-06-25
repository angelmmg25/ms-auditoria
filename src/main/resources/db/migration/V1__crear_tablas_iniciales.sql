CREATE TABLE usuarios (
                          id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          rol VARCHAR(30) NOT NULL
);

CREATE TABLE auditorias (
                            id_auditoria BIGINT AUTO_INCREMENT PRIMARY KEY,
                            entidad VARCHAR(100) NOT NULL,
                            accion VARCHAR(100) NOT NULL,
                            usuario VARCHAR(50) NOT NULL,
                            estado VARCHAR(50) NOT NULL,
                            detalle VARCHAR(500),
                            fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);