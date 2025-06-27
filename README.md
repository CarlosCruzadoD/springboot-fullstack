CREATE DATABASE libreriaSpring;
USE libreriaSpring;

CREATE TABLE IF NOT EXISTS Trabajadores (
    id_Trabajador INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Apellido VARCHAR(100) NOT NULL,
    DNI VARCHAR(20) UNIQUE NOT NULL,
    Telefono VARCHAR(20),
    Direccion VARCHAR(200),
    Correo VARCHAR(100),
    Contrasena VARCHAR(300)
);


CREATE TABLE IF NOT EXISTS Categorias (
    id_Categoria INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Descripcion TEXT
);

CREATE TABLE IF NOT EXISTS Libros (
    id_Libro INT AUTO_INCREMENT PRIMARY KEY,
    Titulo VARCHAR(200) NOT NULL,
    Autor VARCHAR(150) NOT NULL,
    Editorial VARCHAR(100),
    Año_Publicacion INT NOT NULL,
    id_Categoria INT NOT NULL,
    Stock INT NOT NULL,
    FOREIGN KEY (id_Categoria) REFERENCES Categorias(id_Categoria)
);

CREATE TABLE IF NOT EXISTS Prestamos (
    id_Prestamo 	INT AUTO_INCREMENT PRIMARY KEY,
    id_Trabajador 	INT NOT NULL,
    id_Libro 	INT NOT NULL,
    Fecha_Prestamo 	DATE NOT NULL,
    Fecha_Devolucion DATE NOT NULL,
    Estado VARCHAR(20), -- 'Activo', 'Devuelto', 'Retrasado'
    FOREIGN KEY (id_Trabajador) REFERENCES Trabajadores(id_Trabajador),
    FOREIGN KEY (id_Libro) REFERENCES Libros(id_Libro)
);
