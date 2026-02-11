-- Insertar usuarios de prueba (contraseña: "123456" encriptada con BCrypt)
INSERT INTO usuarios (nombre, email, contrasena, activo) VALUES
('Juan Pérez', 'juan@email.com', '$2a$10$ytDMsgTekKTn3M4dyNvgJOBVrKz32y0z3E2FbqYXsurgDz4D9Bte6', TRUE),
('María García', 'maria@email.com', '$2a$12$YpZ5VqJhZ8YqJhZ8YqJhZuPpZ5VqJhZ8YqJhZ8YqJhZ8YqJhZ8YqJ', TRUE),
('Carlos López', 'carlos@email.com', '$2a$12$YpZ5VqJhZ8YqJhZ8YqJhZuPpZ5VqJhZ8YqJhZ8YqJhZ8YqJhZ8YqJ', TRUE);

-- Insertar cursos de prueba
INSERT INTO cursos (nombre, categoria, activo) VALUES
('Spring Boot 3', 'Backend', TRUE),
('React JS', 'Frontend', TRUE),
('Java POO', 'Backend', TRUE),
('SQL y MySQL', 'Base de Datos', TRUE);

-- Insertar tópicos de prueba
INSERT INTO topicos (titulo, mensaje, fecha_creacion, status, autor_id, curso_id) VALUES
('¿Cómo configurar Spring Security?', 'Tengo problemas al configurar Spring Security en mi proyecto. ¿Alguien puede ayudarme?', NOW(), 'ABIERTO', 1, 1),
('Error en JPA', 'Me sale un error al hacer una consulta con JPA. ¿Qué puede ser?', NOW(), 'ABIERTO', 2, 1),
('Hooks en React', '¿Cuál es la diferencia entre useState y useEffect?', NOW(), 'RESPONDIDO', 3, 2);

-- Insertar respuestas de prueba
INSERT INTO respuestas (mensaje, fecha_creacion, solucion, topico_id, autor_id) VALUES
('Debes configurar una clase SecurityConfigurations con @EnableWebSecurity', NOW(), TRUE, 1, 2),
('Revisa tu archivo application.properties, puede ser un problema de conexión', NOW(), FALSE, 2, 1),
('useState es para manejar estado, useEffect es para efectos secundarios', NOW(), TRUE, 3, 1);
