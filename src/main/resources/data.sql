-- Datos de ejemplo: los mismos tipos y reglas del catálogo de demostración del sistema.
INSERT INTO tipos_habitacion (nombre, descripcion, capacidad_adultos, capacidad_ninos, precio_base, porcentaje_impuesto)
VALUES ('Simple', 'Una cama de plaza y media', 1, 1, 60.00, 18.00),
       ('Doble', 'Dos camas o una cama de dos plazas', 2, 2, 90.00, 18.00);

INSERT INTO habitaciones (numero, piso, tipo_habitacion_id, descripcion, estado)
VALUES ('101', 1, 1, 'Vista al jardín', 'DISPONIBLE'),
       ('102', 1, 1, NULL, 'OCUPADA'),
       ('103', 1, 2, NULL, 'DISPONIBLE'),
       ('104', 1, 1, NULL, 'DISPONIBLE'),
       ('201', 2, 2, 'Balcón', 'OCUPADA'),
       ('202', 2, 2, NULL, 'DISPONIBLE'),
       ('203', 2, 1, NULL, 'DISPONIBLE'),
       ('204', 2, 2, NULL, 'DISPONIBLE');

-- Si varias reglas aplican la misma noche, gana la de mayor prioridad (las temporadas tienen 5).
INSERT INTO reglas_tarifa (tipo_habitacion_id, nombre, tipo, fecha_inicio, fecha_fin, dia_semana,
                           tipo_ajuste, porcentaje, prioridad)
VALUES (1, 'Viernes', 'DIA_SEMANA', NULL, NULL, 'FRIDAY', 'INCREMENTO', 10.00, 1),
       (1, 'Sábado', 'DIA_SEMANA', NULL, NULL, 'SATURDAY', 'INCREMENTO', 10.00, 1),
       (1, 'Fiestas de fin de año', 'TEMPORADA', DATE '2026-12-20', DATE '2027-01-02', NULL, 'INCREMENTO', 20.00, 5),
       (1, 'Temporada baja', 'TEMPORADA', DATE '2027-02-01', DATE '2027-03-31', NULL, 'DESCUENTO', 15.00, 5),
       (2, 'Viernes', 'DIA_SEMANA', NULL, NULL, 'FRIDAY', 'INCREMENTO', 10.00, 1),
       (2, 'Sábado', 'DIA_SEMANA', NULL, NULL, 'SATURDAY', 'INCREMENTO', 10.00, 1),
       (2, 'Fiestas de fin de año', 'TEMPORADA', DATE '2026-12-20', DATE '2027-01-02', NULL, 'INCREMENTO', 20.00, 5),
       (2, 'Temporada baja', 'TEMPORADA', DATE '2027-02-01', DATE '2027-03-31', NULL, 'DESCUENTO', 15.00, 5);
