-- Crear la base de datos
CREATE DATABASE AcademiaVirtual;
GO

-- Usar la base de datos
USE AcademiaVirtual;
GO

-- Tabla Profesor
CREATE TABLE Profesor (
    id_profesor INT PRIMARY KEY IDENTITY(1,1),
    nombre NVARCHAR(100) NOT NULL,
    especialidad NVARCHAR(100),
    email NVARCHAR(100) UNIQUE
);

-- Tabla Curso
CREATE TABLE Curso (
    id_curso INT PRIMARY KEY IDENTITY(1,1),
    nombre NVARCHAR(100) NOT NULL,
    creditos INT NOT NULL,
    id_profesor INT NOT NULL,
    FOREIGN KEY (id_profesor) REFERENCES Profesor(id_profesor)
);

-- Tabla Alumno
CREATE TABLE Alumno (
    id_alumno INT PRIMARY KEY IDENTITY(1,1),
    nombre NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE,
    fecha_registro DATE DEFAULT GETDATE()
);

-- Tabla Matricula (relación N:M entre Alumno y Curso)
CREATE TABLE Matricula (
    id_matricula INT PRIMARY KEY IDENTITY(1,1),
    id_alumno INT NOT NULL,
    id_curso INT NOT NULL,
    fecha_matricula DATE DEFAULT GETDATE(),
    nota_final DECIMAL(4,2) CHECK (nota_final BETWEEN 0 AND 20),
    FOREIGN KEY (id_alumno) REFERENCES Alumno(id_alumno),
    FOREIGN KEY (id_curso) REFERENCES Curso(id_curso),
    CONSTRAINT UQ_AlumnoCurso UNIQUE (id_alumno, id_curso) -- evita matrícula duplicada
);
