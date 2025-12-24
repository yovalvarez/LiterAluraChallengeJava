# LiterAlura Challenge - Catálogo de Libros

Sistema de catálogo de libros que consume la API de Gutendex y almacena información en una base de datos PostgreSQL.

## Tecnologías Utilizadas

- Java 21
- Spring Boot 3.5.9
- Spring Data JPA
- PostgreSQL
- Jackson 2.16.0
- HttpClient (Java 11+)

## Requisitos Previos

1. Java 21 instalado
2. PostgreSQL instalado y ejecutándose
3. Maven instalado

## Configuración de la Base de Datos

1. Crear la base de datos en PostgreSQL:
```sql
CREATE DATABASE JavaChallenge;
```

2. Las credenciales están configuradas en `application.properties`:
   - Base de datos: `JavaChallenge`
   - Usuario: `postgres`
   - Contraseña: `root`
   - Puerto: `5432`

Si necesitas cambiar estas credenciales, edita el archivo `src/main/resources/application.properties`.

## Instalación y Ejecución

1. Clonar el repositorio
2. Navegar a la carpeta del proyecto
3. Ejecutar el comando Maven:
```bash
mvn spring-boot:run
```

O compilar y ejecutar:
```bash
mvn clean install
java -jar target/literAluraChallengeJava-0.0.1-SNAPSHOT.jar
```

## Funcionalidades

El sistema presenta un menú interactivo con las siguientes opciones:

### 1. Buscar libro por título
- Busca un libro en la API de Gutendex por título
- Si el libro no existe en la base de datos, lo guarda junto con su autor
- Si ya existe, muestra un mensaje informativo

### 2. Listar libros registrados
- Muestra todos los libros guardados en la base de datos
- Incluye: título, autor, idioma y número de descargas

### 3. Listar autores registrados
- Muestra todos los autores guardados en la base de datos
- Incluye: nombre, año de nacimiento, año de fallecimiento y sus libros

### 4. Listar autores vivos en un determinado año
- Solicita un año al usuario
- Muestra los autores que estaban vivos en ese año

### 5. Listar libros por idioma
- Permite filtrar libros por idioma
- Idiomas disponibles: español (es), inglés (en), francés (fr), portugués (pt)
- Muestra la cantidad de libros encontrados

### 0. Salir
- Cierra la aplicación

## Estructura del Proyecto

```
src/main/java/com/literAluraChallengeJava/literAluraChallengeJava/
├── model/              # Entidades JPA
│   ├── Autor.java
│   └── Libro.java
├── repository/         # Repositorios JPA
│   ├── AutorRepository.java
│   └── LibroRepository.java
├── dto/               # Objetos de transferencia de datos
│   ├── ApiResponse.java
│   ├── AutorDTO.java
│   └── LibroDTO.java
├── service/           # Servicios
│   ├── ConsumoAPI.java
│   └── ConvierteDatos.java
└── LiterAluraChallengeJavaApplication.java  # Clase main con toda la lógica del menú
```

## API Utilizada

- **Gutendex**: https://gutendex.com/books/
- API pública de metadatos de libros del Proyecto Gutenberg

## Notas Importantes

- Cada libro se guarda con solo un autor (el primero de la lista)
- Cada libro se guarda con solo un idioma (el primero de la lista)
- Los libros no se duplican en la base de datos
- Los autores tampoco se duplican en la base de datos
- La aplicación usa Hibernate para crear automáticamente las tablas en la base de datos

## Ejemplo de Uso

```
Elija la opcion a traves de su numero:
1. Buscar libro por titulo
2. Listar libros registrados
3. Listar autores registrados.
4. Listar autores vivos en un determinado año
5. Listar libros por idioma
0. Salir

> 1
Ingrese el nombre del libro que desea buscar:
> Don Quixote

¡Libro guardado exitosamente!
----- LIBRO -----
Título: Don Quixote
Autor: Cervantes Saavedra, Miguel de
Idioma: es
Número de descargas: 50000
-----------------
```



