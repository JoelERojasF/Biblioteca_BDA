CREATE DATABASE biblioteca;
USE biblioteca;

CREATE TABLE usuario(
id_usuario INT PRIMARY KEY,
nombre VARCHAR(100),
correo VARCHAR(120),
telefono VARCHAR(15)
);

CREATE TABLE autor(
id_autor INT PRIMARY KEY,
nombre VARCHAR(100)
);

CREATE TABLE libro(
id_libro INT PRIMARY KEY,
titulo VARCHAR(150),
isbn VARCHAR(20),
anio INT,
existencia INT,
 id_autor INT NOT NULL,
FOREIGN KEY (id_autor) 
REFERENCES autor (id_autor)
);	

CREATE TABLE prestamo(
id_prestamo INT PRIMARY KEY,
fecha_prestamo DATE,
fecha_devolucion DATE,
estado VARCHAR(30),
id_usuario INT NOT NULL,
id_libro INT NOT NULL,

FOREIGN KEY (id_usuario) 
REFERENCES usuario (id_usuario),
FOREIGN KEY (id_libro) 
REFERENCES libro (id_libro)
);
