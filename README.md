# Sakila ORM Data Manager (Java & MySQL)

Proyecto final de **INF514 - Programación II (Java)**. Implementación de un gestor de datos ORM desde cero bajo arquitectura **MVC** conectado mediante JDBC a la base de datos relacional `mysql.sakila`.

---

## Arquitectura y Estructura del Proyecto

El código fuente está organizado bajo el paquete raíz `com.sakila`, aplicando principios de Programación Orientada a Objetos (abstracción, herencia, polimorfismo por sobrecarga, encapsulamiento, agregación/composición y clases/métodos `final`):

* **`com.sakila.models`**: Clase padre abstracta `Entity` y entidades concretas `final` (`Country`, `City`, `Address`, `Customer`, `Film`, `Inventory`, `Rental`, `Payment`) con agregación de objetos para representar las llaves foráneas.
* **`com.sakila.data`**: Interfaz genérica `iDatapost<T>`, clase padre abstracta híbrida `DataContext<T>` (con operaciones CRUD marcadas como `final` y soporte de borrado lógico) y repositorios concretos `final` (`CustomerData`, `FilmData`, `RentalData`, `PaymentData`, etc.).
* **`com.sakila.controllers`**: Controladores MVC (`CustomerController`, `FilmController`, `RentalController`) que gestionan colecciones (`List<T>`) y reglas de negocio.
* **`com.sakila.reports`**: Módulo de inteligencia de negocios (`ReportService`) que calcula métricas estadísticas mediante `HashMap`, análisis de antigüedad (*aging*) de rentas pendientes de devolución y exportación de datos a **CSV** y **JSON**.
* **`com.sakila.utils`**: Gestión de conexión Singleton a MySQL (`DatabaseConnection`) y validaciones de entrada mediante expresiones regulares (`ValidatorUtil`).
* **`com.sakila.views`**: Interfaz interactiva por consola (`MainApp`) con control integral de excepciones.

---

## Requisitos y Ejecución

### Prerrequisitos
* **Java JDK 17** o superior.
* **MySQL Server 8.0+** con la base de datos de ejemplo **`sakila`** instalada en `localhost:3306`.
* **MySQL Connector/J** (incluido dentro del ejecutable `SakilaORMProject.jar`).

### Ejecución desde el archivo JAR
1. Asegúrate de que el servicio de MySQL esté activo con la base de datos `sakila`.
2. Ejecuta en la terminal dentro de la carpeta raíz del proyecto:
```bash
java -jar SakilaORMProject.jar
```

---

## Entregables Incluidos en el Repositorio

* `src/` — Código fuente completo organizado por capas MVC.
* `SakilaORMProject.jar` — Archivo ejecutable compilado con dependencias empaquetadas.
* `doc.zip` — Documentación técnica generada con **Javadoc**.
* Diagrama UML de clases del sistema.

---

## Autor
* **Proyecto Académico:** INF514 - Programación II Java
* **Profesor:** Silverio Del Orbe
