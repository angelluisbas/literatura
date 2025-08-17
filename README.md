# literatura
Challenge Literalura trabajando con Sprint Boot
Aplicación Java con Spring Boot para buscar, almacenar y gestionar libros utilizando la API pública [Gutendex](https://gutendex.com), con persistencia en PostgreSQL.

---

## 🚀 Características principales

- 🔍 Búsqueda de libros por título
- 💾 Almacenamiento en base de datos PostgreSQL
- 🧑‍💼 Gestión de autores e idiomas
- 📊 Consultas especializadas:
  - Autores vivos en un año específico
  - Libros por idioma
  - Listado completo de obras y autores

---

## 🛠️ Tecnologías utilizadas

**Backend:**

- Java 17 ([JDK info](https://openjdk.org/projects/jdk/17/))
- Spring Boot 3.5.4 ([release notes](https://spring.io/blog/2025/07/24/spring-boot-3-5-4-available-now))
- Spring Data JPA
- Hibernate

**Base de datos:**

- PostgreSQL 15 ([novedades](https://www.postgresql.org/about/news/postgresql-15-released-2526/))

**API externa:**

- Gutendex ([documentación](https://github.com/garethbjohnson/gutendex) | [endpoint público](https://api.gutendex.com/books))

---

## 📦 Estructura del proyecto
src/
├── main/
│   ├── java/
│   │   └── com/example/bookmanager/
│   │       ├── config/       # Configuraciones
│   │       ├── controller/   # Controladores
│   │       ├── model/        # Entidades JPA
│   │       ├── repository/   # Repositorios
│   │       ├── service/      # Lógica de negocio
│   │       └── dto/          # Objetos de transferencia
│   └── resources/
│       └── application.properties
└── test/                     # Pruebas unitarias

---

## ⚙️ Configuración requerida

- Java JDK 17 o superior
- PostgreSQL 15+
- Maven
- 
## Uso de la aplicación
Menú interactivo:
=== MENÚ PRINCIPAL ===
1. Buscar libros por título
2. Listar libros agregados
3. Listar autores registrados
4. Listar autores vivos en determinado año
5. Listar libros por idioma
0. Salir





