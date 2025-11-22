-- Database: streamflix

-- DROP DATABASE streamflix;



-- TABLA usuarios
CREATE TABLE usuarios (
    id_usuario SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    genero_preferido VARCHAR(50)
);

-- TABLA peliculas
CREATE TABLE peliculas (
    id_pelicula SERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    genero VARCHAR(50) NOT NULL,
    portada VARCHAR(300)
);

-- TABLA historial_visualizaciones
CREATE TABLE historial_visualizaciones (
    id_historial SERIAL PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_pelicula INT NOT NULL,
    rating INT CHECK (rating BETWEEN 1 AND 5),
    fecha DATE,

    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_pelicula) REFERENCES peliculas(id_pelicula)
);



INSERT INTO usuarios (nombre, edad, genero_preferido) VALUES
('Ana Torres', 25, 'Drama'),
('Luis Ramos', 31, 'Acción'),
('María Soto', 19, 'Terror');

INSERT INTO peliculas (titulo, genero, portada) VALUES
('Kingdom', 'Acción', 'kingdom.jpg'),
('Inception', 'Ciencia Ficción', 'inception.jpg'),
('The Witch', 'Terror', 'witch.jpg'),
('Parasite', 'Drama', 'parasite.jpg');

INSERT INTO historial_visualizaciones (id_usuario, id_pelicula, rating, fecha) VALUES
(1, 1, 5, '2024-11-01'),
(1, 4, 4, '2024-11-10'),
(2, 1, 3, '2024-11-12'),
(3, 3, 5, '2024-11-13');

