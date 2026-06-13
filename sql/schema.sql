-- =============================================
-- ESQUEMA DE BASE DE DATOS - VETERINARIA (Adaptado para Aiven)
-- =============================================

-- Tabla de usuarios (para login/registro)
CREATE TABLE IF NOT EXISTS usuarios (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre     VARCHAR(100) NOT NULL,
    email      VARCHAR(150) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    rol        VARCHAR(20)  NOT NULL DEFAULT 'USER',
    activo     BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Tabla secundaria: Razas
CREATE TABLE IF NOT EXISTS razas (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    descripcion TEXT,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Tabla principal: Mascotas
CREATE TABLE IF NOT EXISTS mascotas (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(100) NOT NULL,
    edad          INT          NOT NULL,
    raza_id       BIGINT       NOT NULL,
    observaciones TEXT,
    created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_mascota_raza FOREIGN KEY (raza_id) REFERENCES razas(id)
);

-- ---- Datos de ejemplo ----
INSERT INTO razas (nombre, descripcion) VALUES
  ('Gran Perro',    'Raza de perros de gran tamaño'),
  ('Perro Pequeño', 'Raza de perros de pequeño tamaño'),
  ('Gato Doméstico','Gato común doméstico'),
  ('Gato Persa',    'Gato de raza persa de pelo largo'),
  ('Conejo',        'Conejo doméstico'),
  ('Ave',           'Aves domésticas varias');

INSERT INTO mascotas (nombre, edad, raza_id, observaciones) VALUES
  ('Pluto',  5, 1, 'Es un perro muy longevo'),
  ('Tobi',   6, 1, 'Perro activo, necesita ejercicio diario'),
  ('Yaky',   3, 2, 'Muy amigable'),
  ('Luna',   2, 3, 'Gata tranquila'),
  ('Botas',  3, 4, 'Gato persa color blanco'),
  ('Mocca',  1, 2, 'Cachorra en tratamiento de vacunas'),
  ('Simba',  4, 1, 'Alérgico a ciertos alimentos'),
  ('Nieve',  7, 4, 'Requiere cepillado frecuente'),
  ('Coco',   2, 5, 'Conejo doméstico dócil'),
  ('Perico', 1, 6, 'Loro verde de compañía');

-- Usuario admin (contraseña: admin123)
INSERT INTO usuarios (nombre, email, password, rol) VALUES
  ('Administrador', 'admin@veterinaria.com',
   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWa', 'ADMIN');