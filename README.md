# 📚 LiterAlura - Catálogo de Libros

**LiterAlura** es una aplicación de consola desarrollada en Java utilizando **Spring Boot**. El proyecto permite a los usuarios buscar libros a través de la API de [Gutendex](https://gutendex.com/), almacenar las obras y autores en una base de datos relacional (PostgreSQL) y realizar diversas consultas sobre los datos registrados de forma persistente.

---

## 🚀 Características

* **Búsqueda de libros por título:** Obtiene datos directamente desde la API externa y los persiste en la base de datos local.
* **Listado de libros guardados:** Visualiza todas las obras que han sido registradas previamente.
* **Gestión de Autores:** Listado de autores registrados con sus fechas de nacimiento y fallecimiento.
* **Filtro temporal:** Búsqueda inteligente de autores que estaban vivos en un año determinado.
* **Filtro por idioma:** Clasificación y conteo de libros según su lenguaje (español, inglés, francés, portugués).

---

## 🛠️ Tecnologías Utilizadas

* **Java 21**
* **Spring Boot 3.x**
* **Spring Data JPA:** Para la persistencia y mapeo de objetos a la base de datos.
* **PostgreSQL:** Como motor de base de datos relacional.
* **Jackson:** Para el parseo de JSON mediante el uso de **Java Records**.
* **Maven:** Gestión de dependencias y construcción del proyecto.

---

## 📋 Requisitos Previos

* **Java JDK 21** o superior.
* **PostgreSQL** instalado y configurado.
* Una herramienta para clonar el repositorio (Git).

---

## 🔧 Configuración e Instalación

1.  **Clona el repositorio:**
    ```bash
    git clone [https://github.com/TU_USUARIO/literalura.git](https://github.com/TU_USUARIO/literalura.git)
    ```

2.  **Configura la base de datos:**
    Crea una base de datos llamada `literalura` en tu PostgreSQL. Luego, edita el archivo `src/main/resources/application.properties` con tus credenciales locales:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
    spring.datasource.username=tu_usuario_postgres
    spring.datasource.password=tu_contraseña
    ```

3.  **Compila y ejecuta la aplicación:**
    Ejecuta el siguiente comando en la raíz del proyecto:
    ```bash
    mvn spring-boot:run
    ```

---

## 🖥️ Menú de la Aplicación

Al iniciar, se desplegará un menú interactivo en la consola con las siguientes opciones:

1.  **Buscar por autor u obra:** Permite ingresar el nombre de un libro. El sistema lo busca en la API y lo guarda en la DB si encuentra una coincidencia.
2.  **Listar todos los libros:** Muestra el ID, Título, Autor e Idioma de las obras en la base de datos.
3.  **Lista de autores:** Muestra todos los escritores registrados.
4.  **Autores vivos por año:** Consulta qué autores estaban vivos en el año que el usuario proporcione.
5.  **Libros por idioma:** Filtra la colección por códigos de idioma (ej: `es`, `en`).

---

## 📂 Estructura Principal

* `model`: Contiene las entidades JPA (`Libro`, `Autor`) y los Records para el mapeo del JSON.
* `repository`: Interfaces que manejan las consultas SQL/JPQL a la base de datos.
* `service`: Clases para el consumo de la API externa y la lógica de conversión de datos.
* `principal`: Clase que gestiona el flujo de la interfaz de usuario por consola.

---
