CREATE TABLE usuario (
    id_usuario VARCHAR(128) PRIMARY KEY,
    correo VARCHAR(150) NOT NULL UNIQUE,
    contrasena VARCHAR(255),
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    foto VARCHAR(255),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    rol VARCHAR(20) NOT NULL DEFAULT 'CLIENTE',
    CONSTRAINT ck_usuario_rol CHECK (rol IN ('CLIENTE', 'ADMIN'))
);

CREATE TABLE autor (
    id_autor SERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    biografia TEXT,
    fecha_nacimiento DATE
);

CREATE TABLE cliente (
    id_usuario VARCHAR(128) PRIMARY KEY,
    CONSTRAINT fk_cliente_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);

CREATE TABLE administrador (
    id_usuario VARCHAR(128) PRIMARY KEY,
    cargo VARCHAR(60) NOT NULL,
    CONSTRAINT fk_admin_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);

CREATE TABLE libro (
    id_libro SERIAL PRIMARY KEY,
    id_autor INT NOT NULL,
    id_administrador VARCHAR(128) NOT NULL,
    nombre VARCHAR(200) NOT NULL,
    edicion VARCHAR(50),
    descripcion TEXT,
    editorial VARCHAR(100),
    estado VARCHAR(30) DEFAULT 'Disponible',
    anio INT,
    isbn VARCHAR(20) UNIQUE,
    precio DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    imagen VARCHAR(255),
    categoria VARCHAR(80),
    CONSTRAINT fk_libro_autor FOREIGN KEY (id_autor) REFERENCES autor(id_autor),
    CONSTRAINT fk_libro_admin
        FOREIGN KEY (id_administrador) REFERENCES administrador(id_usuario)
);

CREATE TABLE direccion (
    id_direccion SERIAL PRIMARY KEY,
    id_usuario VARCHAR(128) NOT NULL,
    departamento VARCHAR(80) NOT NULL,
    ciudad VARCHAR(80) NOT NULL,
    barrio VARCHAR(80),
    direccion VARCHAR(150) NOT NULL,
    detalles_direccion VARCHAR(150),
    codigo_postal VARCHAR(20),
    CONSTRAINT fk_direccion_cliente
        FOREIGN KEY (id_usuario) REFERENCES cliente(id_usuario) ON DELETE CASCADE
);

CREATE TABLE carrito (
    id_carrito SERIAL PRIMARY KEY,
    id_usuario VARCHAR(128) NOT NULL UNIQUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_carrito_cliente
        FOREIGN KEY (id_usuario) REFERENCES cliente(id_usuario) ON DELETE CASCADE
);

CREATE TABLE detalle_carrito (
    id_carrito INT NOT NULL,
    id_libro INT NOT NULL,
    cantidad INT NOT NULL DEFAULT 1 CHECK (cantidad > 0),
    PRIMARY KEY (id_carrito, id_libro),
    CONSTRAINT fk_detcarrito_carrito
        FOREIGN KEY (id_carrito) REFERENCES carrito(id_carrito) ON DELETE CASCADE,
    CONSTRAINT fk_detcarrito_libro
        FOREIGN KEY (id_libro) REFERENCES libro(id_libro) ON DELETE CASCADE
);

CREATE TABLE pedido (
    id_pedido SERIAL PRIMARY KEY,
    id_usuario VARCHAR(128) NOT NULL,
    id_direccion INT NOT NULL,
    fecha_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(40) NOT NULL DEFAULT 'Pendiente',
    referencia VARCHAR(100) UNIQUE,
    subtotal DECIMAL(10, 2) NOT NULL,
    descuento DECIMAL(10, 2) DEFAULT 0.00,
    costo_envio DECIMAL(10, 2) DEFAULT 0.00,
    total DECIMAL(10, 2) NOT NULL,
    metodo_pago VARCHAR(50) NOT NULL,
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (id_usuario) REFERENCES cliente(id_usuario),
    CONSTRAINT fk_pedido_direccion FOREIGN KEY (id_direccion) REFERENCES direccion(id_direccion)
);

CREATE TABLE detalle_pedido (
    id_detalle SERIAL PRIMARY KEY,
    id_pedido INT NOT NULL,
    id_libro INT NOT NULL,
    cantidad INT NOT NULL CHECK (cantidad > 0),
    precio_unitario DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_detpedido_pedido
        FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido) ON DELETE CASCADE,
    CONSTRAINT fk_detpedido_libro FOREIGN KEY (id_libro) REFERENCES libro(id_libro)
);

CREATE TABLE resena (
    id_resena SERIAL PRIMARY KEY,
    id_usuario VARCHAR(128) NOT NULL,
    id_libro INT NOT NULL,
    titulo VARCHAR(120) NOT NULL,
    calificacion INT NOT NULL CHECK (calificacion BETWEEN 1 AND 5),
    comentario TEXT,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_resena_cliente
        FOREIGN KEY (id_usuario) REFERENCES cliente(id_usuario) ON DELETE CASCADE,
    CONSTRAINT fk_resena_libro
        FOREIGN KEY (id_libro) REFERENCES libro(id_libro) ON DELETE CASCADE
);
