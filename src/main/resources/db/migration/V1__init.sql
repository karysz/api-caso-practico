-- ===== Esquema PostgreSQL =====
CREATE SEQUENCE persona_seq START 1;
CREATE SEQUENCE cuenta_seq START 1;
CREATE SEQUENCE movimiento_seq START 1;

-- Extensión para UUID
CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- PERSONA
CREATE TABLE persona (
  id_persona        BIGINT PRIMARY KEY DEFAULT nextval('persona_seq'),
  nombre            VARCHAR(120) NOT NULL,
  genero            VARCHAR(20),
  edad              INT,
  identificacion    VARCHAR(20) UNIQUE NOT NULL,
  direccion         VARCHAR(200),
  telefono          VARCHAR(20),
  -- auditoría
  fecha_creacion    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
  usuario_creacion  VARCHAR(60),
  ip_equipo         VARCHAR(60)
);

-- CLIENTE (PK=FK a persona) con UUID generado en BD
CREATE TABLE cliente (
  id_cliente        BIGINT PRIMARY KEY REFERENCES persona(id_persona) ON DELETE CASCADE,
  cliente_uid       UUID NOT NULL DEFAULT gen_random_uuid(),
  contrasena        VARCHAR(120) NOT NULL,
  estado            BOOLEAN NOT NULL,
  -- auditoría
  fecha_creacion    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
  usuario_creacion  VARCHAR(60),
  ip_equipo         VARCHAR(60),
  CONSTRAINT uk_cliente_uid UNIQUE (cliente_uid)
);

-- CUENTA
CREATE TABLE cuenta (
  id_cuenta         BIGINT PRIMARY KEY DEFAULT nextval('cuenta_seq'),
  numero_cuenta     VARCHAR(30) NOT NULL UNIQUE,
  tipo_cuenta       VARCHAR(20) NOT NULL,    -- AHORRO | CORRIENTE
  saldo_inicial     NUMERIC(15,2) NOT NULL,
  estado            BOOLEAN NOT NULL,
  id_cliente        BIGINT NOT NULL REFERENCES cliente(id_cliente),
  -- auditoría
  fecha_creacion    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
  usuario_creacion  VARCHAR(60),
  ip_equipo         VARCHAR(60)
);

-- MOVIMIENTO
CREATE TABLE movimiento (
  id_movimiento     BIGINT PRIMARY KEY DEFAULT nextval('movimiento_seq'),
  fecha             TIMESTAMP WITH TIME ZONE NOT NULL,
  tipo_movimiento   VARCHAR(20) NOT NULL,   -- DEPOSITO | RETIRO
  valor             NUMERIC(15,2) NOT NULL, -- + depósito, - retiro
  saldo             NUMERIC(15,2) NOT NULL, -- saldo tras el movimiento
  id_cuenta         BIGINT NOT NULL REFERENCES cuenta(id_cuenta) ON DELETE CASCADE,
  -- auditoría
  fecha_creacion    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
  usuario_creacion  VARCHAR(60),
  ip_equipo         VARCHAR(60)
);

-- (Opcional, útil para reportes/rangos)
CREATE INDEX IF NOT EXISTS idx_mov_cuenta_fecha ON movimiento(id_cuenta, fecha DESC);

-- ===== Datos de ejemplo =====
-- Personas (IDs explícitos)
INSERT INTO persona (id_persona, nombre, identificacion, direccion, telefono, genero, edad, usuario_creacion, ip_equipo)
VALUES
  (1, 'Jose Lema', '1723456789', 'Otavalo sn y principal', '098254785', 'M', 32, 'seed', '127.0.0.1'),
  (2, 'Marianela Montalvo', '1711122233', 'Amazonas y NNUU', '097548965', 'F', 28, 'seed', '127.0.0.1'),
  (3, 'Juan Osorio', '1719988776', '13 junio y Equinoccial', '098874587', 'M', 35, 'seed', '127.0.0.1');

-- Clientes (PK = id_persona). cliente_uid se genera por DEFAULT
INSERT INTO cliente (id_cliente, contrasena, estado, usuario_creacion, ip_equipo)
VALUES
  (1, '1234', TRUE, 'seed', '127.0.0.1'),
  (2, '5678', TRUE, 'seed', '127.0.0.1'),
  (3, '1245', TRUE, 'seed', '127.0.0.1');

-- Cuentas (IDs explícitos)
INSERT INTO cuenta (id_cuenta, numero_cuenta, tipo_cuenta, saldo_inicial, estado, id_cliente, usuario_creacion, ip_equipo)
VALUES
  (1, '478758', 'AHORRO',    2000, TRUE, 1, 'seed', '127.0.0.1'),
  (2, '225487', 'CORRIENTE',  100, TRUE, 2, 'seed', '127.0.0.1'),
  (3, '495878', 'AHORRO',       0, TRUE, 3, 'seed', '127.0.0.1'),
  (4, '496825', 'AHORRO',     540, TRUE, 2, 'seed', '127.0.0.1'),
  (5, '585545', 'CORRIENTE', 1000, TRUE, 1, 'seed', '127.0.0.1');

-- ===== Sincronizar secuencias (DESPUÉS de insertar) =====
-- Nota: GREATEST(..., 1) evita setear 0.
SELECT setval('persona_seq',    GREATEST((SELECT COALESCE(MAX(id_persona),    1) FROM persona),    1));
SELECT setval('cuenta_seq',     GREATEST((SELECT COALESCE(MAX(id_cuenta),     1) FROM cuenta),     1));
SELECT setval('movimiento_seq', GREATEST((SELECT COALESCE(MAX(id_movimiento), 1) FROM movimiento), 1));
