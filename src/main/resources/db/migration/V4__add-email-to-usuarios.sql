-- V4__add-email-to-usuarios.sql
ALTER TABLE usuarios ADD COLUMN email VARCHAR(255) NOT NULL DEFAULT '';

