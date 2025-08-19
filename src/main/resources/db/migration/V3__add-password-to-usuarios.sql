-- V3__add-password-to-usuarios.sql
ALTER TABLE usuarios ADD COLUMN password VARCHAR(255) NOT NULL;

