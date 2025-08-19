# 📚 Foro Hub

Foro Hub es una aplicación backend desarrollada con **Spring Boot** que permite la gestión de tópicos en un foro académico.  
Cada tópico pertenece a un **usuario (autor)** y contiene información como título, mensaje, fecha de creación, curso y estado.

---

## 🚀 Tecnologías utilizadas

- **Java 17+**
- **Spring Boot 3**
- **Spring Data JPA**
- **Spring Validation**
- **Lombok**
- **Flyway** (para migraciones de base de datos)
- **MySQL** (base de datos relacional)

---

## 🗄️ Modelado de la Base de Datos

### Tabla `usuarios`
- `id` (BIGINT, PK, AUTO_INCREMENT)  
- `nombre` (VARCHAR)  
- `email` (VARCHAR, único)  
- `password` (VARCHAR)  

### Tabla `topicos`
- `id` (BIGINT, PK, AUTO_INCREMENT)  
- `titulo` (VARCHAR)  
- `mensaje` (TEXT)  
- `fecha_creacion` (DATETIME)  
- `curso` (VARCHAR)  
- `estado` (VARCHAR)  
- `autor_id` (BIGINT, FK → usuarios.id)  

📌 Relación:  
- Un **usuario** puede tener muchos **tópicos**  
- Un **tópico** pertenece a un único **usuario**

---

## ⚙️ Configuración

En el archivo `application.properties` debes configurar tu conexión a la base de datos MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foro_hub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Flyway
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
```

---

## 📦 Migraciones con Flyway

En la carpeta `src/main/resources/db/migration` debes crear tus scripts SQL:

- `V1__create_table_usuarios.sql`
- `V2__create_table_topicos.sql`

Ejemplo `V2__create_table_topicos.sql`:

```sql
CREATE TABLE topicos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(200) NOT NULL,
    mensaje TEXT NOT NULL,
    fecha_creacion DATETIME NOT NULL,
    curso VARCHAR(100) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    autor_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (autor_id) REFERENCES usuarios(id)
);
```

---


## 🔥 Endpoints principales

### Usuarios
- `POST /usuarios` → Registrar un nuevo usuario  
- `GET /usuarios` → Listar usuarios  

### Tópicos
- `POST /topicos` → Crear un nuevo tópico  
- `GET /topicos` → Listar todos los tópicos  
- `GET /topicos/{id}` → Obtener un tópico por id  
- `PUT /topicos/{id}` → Actualizar un tópico  
- `DELETE /topicos/{id}` → Eliminar un tópico  

---

## 🧪 Pruebas

Puedes probar la API con **Insomnia** o **Postman**.  
Ejemplo de request para crear un tópico:

```json
POST /topicos
{
  "titulo": "Duda sobre Spring Boot",
  "mensaje": "¿Cómo se configuran las migraciones con Flyway?",
  "curso": "Programación Avanzada",
  "autorId": 1
}
```

---

## 📌 Notas

- El proyecto está centrado en la gestión de **tópicos**, pero se incluye el manejo básico de usuarios.  
- Se utiliza **Lombok** para reducir el boilerplate (`@Getter`, `@NoArgsConstructor`, `@AllArgsConstructor`, etc.).  
- Las migraciones deben ejecutarse **siempre con el proyecto detenido**.  
- Los tópicos se crean con **estado inicial `ABIERTO`**.  

---
