-- V1__init.sql (PostgreSQL)
CREATE SCHEMA IF NOT EXISTS devkspractica;
SET search_path = devkspractica, public;

CREATE TABLE persona (
  id BIGSERIAL PRIMARY KEY,
  nombre VARCHAR(200) NOT NULL,
  genero VARCHAR(20),
  edad INT,
  identificacion VARCHAR(50) UNIQUE NOT NULL,
  direccion VARCHAR(300),
  telefono VARCHAR(20),
  fec_registro TIMESTAMP WITH TIME ZONE DEFAULT now(),
  fec_actualizacion TIMESTAMP WITH TIME ZONE
);

CREATE TABLE cliente (
  id_cliente BIGSERIAL PRIMARY KEY,
  id_persona BIGINT NOT NULL REFERENCES persona(id) ON DELETE CASCADE,
  contrasena VARCHAR(255) NOT NULL,
  estado BOOLEAN DEFAULT TRUE,
  fec_registro TIMESTAMP WITH TIME ZONE DEFAULT now(),
  fec_actualizacion TIMESTAMP WITH TIME ZONE
);

CREATE TABLE cuenta (
  id_cuenta BIGSERIAL PRIMARY KEY,
  numero_cuenta VARCHAR(50) UNIQUE NOT NULL,
  tipo VARCHAR(50) NOT NULL,
  saldo_inicial NUMERIC(18,2) NOT NULL DEFAULT 0,
  estado BOOLEAN DEFAULT TRUE,
  id_cliente BIGINT NOT NULL REFERENCES cliente(id_cliente) ON DELETE CASCADE,
  fec_registro TIMESTAMP WITH TIME ZONE DEFAULT now(),
  fec_actualizacion TIMESTAMP WITH TIME ZONE
);

CREATE TABLE movimiento (
  movimiento_id BIGSERIAL PRIMARY KEY,
  id_cuenta BIGINT NOT NULL REFERENCES cuenta(id_cuenta) ON DELETE CASCADE,
  fecha TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
  tipo_movimiento VARCHAR(20) NOT NULL,
  valor NUMERIC(18,2) NOT NULL,
  saldo NUMERIC(18,2) NOT NULL,
  descripcion VARCHAR(500),
  fec_registro TIMESTAMP WITH TIME ZONE DEFAULT now(),
  fec_actualizacion TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_movimiento_cuenta_fecha ON movimiento(id_cuenta, fecha);