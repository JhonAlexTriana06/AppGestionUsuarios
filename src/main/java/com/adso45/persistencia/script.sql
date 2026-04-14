/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  Dario
 * Created: 27 mar 2026
 */

-- 1. Eliminar la BD
DROP DATABASE IF EXISTS personas_db;
-- 2. Crear la BD
CREATE DATABASE personas_db;
-- 3. Usar la BD
USE personas_db;
-- 4. Crear la tabla Personas
CREATE TABLE personas (
    indTipoDocumento INT NOT NULL,
    tipoDocumento VARCHAR(2) NOT NULL,
    identificacion VARCHAR(20) PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,    
    indGenero INT NOT NULL,
    txtGenero VARCHAR(20) NOT NULL,
    fechaNacimiento DATE NOT NULL
);