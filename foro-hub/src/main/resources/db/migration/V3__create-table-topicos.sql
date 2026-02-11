CREATE TABLE topicos (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         titulo VARCHAR(200) NOT NULL,
                         mensaje VARCHAR(255) NOT NULL, -- CAMBIO: De TEXT a VARCHAR(255)
                         fecha_creacion DATETIME NOT NULL,
                         status VARCHAR(50) NOT NULL,
                         autor_id BIGINT NOT NULL,
                         curso_id BIGINT NOT NULL,

                         PRIMARY KEY (id),
                         CONSTRAINT fk_topicos_usuarios FOREIGN KEY (autor_id) REFERENCES usuarios(id),
                         CONSTRAINT fk_topicos_cursos FOREIGN KEY (curso_id) REFERENCES cursos(id),
                         CONSTRAINT uk_topicos_titulo_mensaje UNIQUE (titulo, mensaje)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;