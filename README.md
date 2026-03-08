# Literalura - Catálogo de Libros

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)

## Descripción del Proyecto

Literalura es una aplicación de consola (Command Line Interface) desarrollada en Java con Spring Boot. Su objetivo principal es consumir la API pública de **Gutendex** para buscar libros, procesar el formato JSON resultante y almacenar la información de los libros y sus respectivos autores en una base de datos relacional **PostgreSQL**.

Este proyecto es la resolución del challenge final de la especialización Backend del programa Oracle Next Education (ONE).

##  Funcionalidades

El sistema ofrece un menú interactivo con las siguientes opciones:

1. **Buscar libro por título:** Consume la API de Gutendex, traduce el JSON y guarda el libro y su autor en la base de datos (evitando duplicados y manejando la relación Uno a Muchos).
2. **Listar libros registrados:** Recupera y muestra todos los libros almacenados en la base de datos local usando Spring Data JPA.
3. **Listar autores registrados:** Muestra el catálogo de autores almacenados, incluyendo sus años de nacimiento y fallecimiento.
4. **Listar autores vivos en un determinado año:** Utiliza *Derived Queries* para filtrar la base de datos y mostrar qué autores estaban vivos en el año ingresado por el usuario.
5. **Listar libros por idioma:** Filtra los libros registrados según su idioma (es, en, fr, pt) y genera estadísticas dinámicas (cantidad total, promedio de descargas) utilizando **Java Streams**.

##  Tecnologías Utilizadas

* **Java 17+**
* **Spring Boot** (Lógica base y dependencias)
* **Spring Data JPA / Hibernate** (Persistencia de datos y ORM)
* **PostgreSQL** (Base de datos relacional)
* **Jackson (ObjectMapper)** (Deserialización de JSON a Java Records)
* **Gutendex API** (Fuente de datos externa)

## Instalación y Ejecución

### Requisitos previos
* Tener instalado Java JDK (17 o superior).
* Tener instalado Maven.
* Tener instalado PostgreSQL y pgAdmin.

### Pasos
1. Clona este repositorio en tu máquina local.
2. Abre el proyecto en tu IDE favorito (IntelliJ IDEA recomendado).
3. Abre el archivo `src/main/resources/application.properties` y configura tus credenciales de PostgreSQL:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/tu_base_de_datos
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña

4. Ejecuta la clase principal LiteraluraApplication.java.

5. ¡Interactúa con el menú directamente desde la consola de tu IDE!
 
Autor
Desarrollado por [Luis Humberto Cambronero Coto]