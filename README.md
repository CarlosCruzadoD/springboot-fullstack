Base de datos: 

CREATE DATABASE libreriaSpring;
USE libreriaSpring;

CREATE TABLE IF NOT EXISTS Usuarios (
    id_Usuario INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Apellido VARCHAR(100) NOT NULL,
    DNI VARCHAR(20) UNIQUE NOT NULL,
    Telefono VARCHAR(20),
    Direccion VARCHAR(200),
    Correo VARCHAR(100),
    Contrasena VARCHAR(300)
);

SELECT * from Usuarios;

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
    id_Prestamo INT AUTO_INCREMENT PRIMARY KEY,
    id_Usuario INT NOT NULL,
    Fecha_Prestamo DATE NOT NULL,
    Fecha_Devolucion_Estimada DATE NOT NULL,
    Estado ENUM('Activo', 'Devuelto', 'Retrasado') DEFAULT 'Activo',
    FOREIGN KEY (id_Usuario) REFERENCES Usuarios(id_Usuario)
);

CREATE TABLE IF NOT EXISTS Historial (
    id_Historial INT AUTO_INCREMENT PRIMARY KEY,
    id_Prestamo INT NOT NULL,
    id_Libro INT NOT NULL,
    Cantidad INT DEFAULT 1,
    FOREIGN KEY (id_Prestamo) REFERENCES Prestamos(id_Prestamo),
    FOREIGN KEY (id_Libro) REFERENCES Libros(id_Libro)
);

CREATE TABLE IF NOT EXISTS Devoluciones (
    id_Devolucion INT AUTO_INCREMENT PRIMARY KEY,
    id_Prestamo INT NOT NULL,
    Fecha_Devolucion DATE NOT NULL,
    Observaciones TEXT,
    FOREIGN KEY (id_Prestamo) REFERENCES Prestamos(id_Prestamo)
);
