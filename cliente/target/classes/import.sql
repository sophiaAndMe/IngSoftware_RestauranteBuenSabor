-- Creamos mesas iniciales incluyendo el ID (mesa_id)
-- Esto asegura que el ID 1 exista para tu prueba
INSERT INTO mesas (mesa_id, numero_mesa, capacidad, ubicacion) VALUES (1, 1, 2, 'Ventana');
INSERT INTO mesas (mesa_id, numero_mesa, capacidad, ubicacion) VALUES (2, 2, 4, 'Centro');
INSERT INTO mesas (mesa_id, numero_mesa, capacidad, ubicacion) VALUES (3, 3, 6, 'Terraza');

-- Creamos un administrador (HU-02) 
INSERT INTO administradores (id, nombre_usuario, password) VALUES (1, 'admin_luis', 'password123');