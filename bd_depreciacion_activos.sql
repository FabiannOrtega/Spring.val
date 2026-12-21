USE depreciacion_db;
select * from usuarios;
select * from departamentos;

-- Tabla de departamentos
CREATE TABLE departamentos (
    id_departamento VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255)
);

create table Logs(
calcular_depreciacion
);

SELECT a.id_activo, a.valor_adquisicion, a.valor_residual, t.vida_util
FROM activos a
JOIN tipos_activos t ON a.id_tipo_activo = t.id_tipo_activo
JOIN activo_depreciacion ad ON a.id_activo = ad.id_activo
WHERE ad.estado = 'activo';




-- Tabla de usuarios (personas que usan el sistema)
CREATE TABLE usuarios (
    id_usuario VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    primer_apellido VARCHAR(100),
    segundo_apellido VARCHAR(100),
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    id_departamento VARCHAR(50), -- opcional: usuario puede pertenecer a un departamento
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento)
);

-- Tabla de tipos de depreciación (Lineal, Saldo Decreciente, etc.)
CREATE TABLE tipos_depreciacion (
    id_tipo_depreciacion VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL, 
    descripcion VARCHAR(255)
);

-- Tabla de tipos de activos
CREATE TABLE tipos_activos (
    id_tipo VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    vida_util INT NOT NULL, -- vida útil en años
    id_tipo_depreciacion VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_tipo_depreciacion) REFERENCES tipos_depreciacion(id_tipo_depreciacion)
);

-- Tabla de activos asignados a departamentos
CREATE TABLE activos (
    id_activo VARCHAR(50) PRIMARY KEY,
    id_departamento VARCHAR(50) NOT NULL,
    id_tipo VARCHAR(50) NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    fecha_adquisicion DATE NOT NULL,
    valor_adquisicion DECIMAL(12,2) NOT NULL,
    valor_residual DECIMAL(12,2) DEFAULT 0,
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento),
    FOREIGN KEY (id_tipo) REFERENCES tipos_activos(id_tipo)
);

-- Tabla de periodos de depreciación (anual, mensual, trimestral)
CREATE TABLE periodos (
    id_periodo VARCHAR(50) PRIMARY KEY,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    descripcion VARCHAR(100)
);

-- Tabla de depreciación histórica
CREATE TABLE historico_depreciacion (
    id_historico VARCHAR(50) PRIMARY KEY,
    id_activo VARCHAR(50) NOT NULL,
    id_periodo VARCHAR(50) NOT NULL,
    valor_depreciado DECIMAL(12,2) NOT NULL, -- cuánto se depreció en ese periodo
    valor_libro DECIMAL(12,2) NOT NULL,      -- valor contable después del periodo
    FOREIGN KEY (id_activo) REFERENCES activos(id_activo),
    FOREIGN KEY (id_periodo) REFERENCES periodos(id_periodo)
);

-- Tabla intermedia: activos habilitados para depreciación
CREATE TABLE activo_depreciacion (
    id_activo_depreciacion VARCHAR(50) PRIMARY KEY,
    id_activo VARCHAR(50) NOT NULL,
    id_tipo_depreciacion VARCHAR(50) NOT NULL,
    fecha_inicio DATE NOT NULL, -- desde cuándo empieza a depreciarse
    estado VARCHAR(20) DEFAULT 'activo', -- activo, pausado, finalizado
    FOREIGN KEY (id_activo) REFERENCES activos(id_activo),
    FOREIGN KEY (id_tipo_depreciacion) REFERENCES tipos_depreciacion(id_tipo_depreciacion),
    UNIQUE KEY unq_activo (id_activo) -- un activo solo puede tener un registro activo
);


SELECT * FROM periodos;
DELETE FROM logs;
SELECT * FROM logs;

CREATE TABLE logs (
    id_log BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    mensaje VARCHAR(500),
    detalle_tecnico TEXT
);

select * from historico_depreciacion;



--- Departamentos adicionales para expansión
INSERT INTO departamentos (id_departamento, nombre, descripcion) VALUES 
('DEP_PROD', 'Producción', 'Planta de fabricación y ensamblaje'),
('DEP_MARK', 'Marketing', 'Publicidad, diseño y redes sociales'),
('DEP_SERV', 'Servicios Generales', 'Limpieza, seguridad y mensajería');

-- Tipos de Activos con reglas de negocio variadas
INSERT INTO tipos_activos (id_tipo, nombre, vida_util, id_tipo_depreciacion) VALUES 
('TIPO_MAQ_IND', 'Maquinaria Industrial', 10, 'DEP_LIN'),
('TIPO_MOT_REH', 'Motos de Reparto', 3, 'DEP_LIN'),
('TIPO_EQU_FOTO', 'Equipo Fotográfico', 4, 'DEP_LIN'),
('TIPO_MONT', 'Montacargas', 8, 'DEP_LIN');


-- Usuarios de los nuevos departamentos
INSERT INTO usuarios (id_usuario, nombre, primer_nombre, segundo_nombre, email, password, id_departamento) VALUES 
('USR_07', 'Gte Produccion', 'Hugo', 'Víctor', 'hugo.p@empresa.com', 'pass_404', 'DEP_PROD'),
('USR_08', 'Coord Marketing', 'Elena', 'Sofía', 'elena.m@empresa.com', 'pass_505', 'DEP_MARK');

-- Activos: Mezclamos compras de diferentes años (2022, 2023, 2024)
INSERT INTO activos (id_activo, id_departamento, id_tipo, nombre, descripcion, fecha_adquisicion, valor_adquisicion, valor_residual) VALUES 
-- Producción
('ACT_020', 'DEP_PROD', 'TIPO_MAQ_IND', 'Prensa Hidráulica X1', 'Prensa de 50 toneladas', '2022-01-15', 45000.00, 5000.00),
('ACT_021', 'DEP_PROD', 'TIPO_MAQ_IND', 'Torno CNC Precision', 'Torno automatizado serie 500', '2023-03-10', 28000.00, 3000.00),

-- Marketing
('ACT_022', 'DEP_MARK', 'TIPO_EQU_FOTO', 'Cámara Sony A7R V', 'Cámara mirrorless 61MP', '2024-01-05', 3800.00, 400.00),
('ACT_023', 'DEP_MARK', 'TIPO_COMP', 'Workstation Edición', 'Mac Studio M2 Ultra', '2023-11-20', 5500.00, 500.00),

-- Servicios y Logística
('ACT_024', 'DEP_SERV', 'TIPO_MOT_REH', 'Moto Mensajería 01', 'Yamaha YBR 125', '2023-05-15', 2200.00, 200.00),
('ACT_025', 'DEP_SERV', 'TIPO_MOT_REH', 'Moto Mensajería 02', 'Yamaha YBR 125', '2024-02-10', 2200.00, 200.00),
('ACT_026', 'DEP_LOG', 'TIPO_MONT', 'Montacargas Eléctrico', 'Linde E20 - Cap. 2 Ton', '2022-06-30', 24000.00, 4000.00);


-- Depreciación Acumulada de la Prensa (ACT_020): (45000-5000)/10 = 4000 anual
INSERT INTO historico_depreciacion (id_historico, id_activo, id_periodo, valor_depreciado, valor_libro) VALUES 
('HIST_018', 'ACT_020', 'PER_2022_01', 4000.00, 41000.00),
('HIST_019', 'ACT_020', 'PER_2023_01', 4000.00, 37000.00),
('HIST_020', 'ACT_020', 'PER_2024_01', 4000.00, 33000.00);

-- Depreciación Acumulada del Montacargas (ACT_026): (24000-4000)/8 = 2500 anual
INSERT INTO historico_depreciacion (id_historico, id_activo, id_periodo, valor_depreciado, valor_libro) VALUES 
('HIST_021', 'ACT_026', 'PER_2022_01', 2500.00, 21500.00),
('HIST_022', 'ACT_026', 'PER_2023_01', 2500.00, 19000.00),
('HIST_023', 'ACT_026', 'PER_2024_01', 2500.00, 16500.00);

-- Depreciación de la Moto 01 (ACT_024): (2200-200)/3 = 666.67 anual
INSERT INTO historico_depreciacion (id_historico, id_activo, id_periodo, valor_depreciado, valor_libro) VALUES 
('HIST_024', 'ACT_024', 'PER_2023_01', 666.67, 1533.33),
('HIST_025', 'ACT_024', 'PER_2024_01', 666.67, 866.66);

