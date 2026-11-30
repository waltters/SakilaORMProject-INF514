# Sakila ORM Data Manager (Java & MySQL)

Proyecto final - Programación II **. Implementación de un gestor de datos ORM desde cero bajo arquitectura **MVC** conectado mediante JDBC a la base de datos relacional `mysql.sakila`.

---

## Arquitectura y Estructura del Proyecto

El código fuente está organizado bajo el paquete raíz `com.sakila`, aplicando principios de Programación Orientada a Objetos (abstracción, herencia, polimorfismo por sobrecarga, encapsulamiento, agregación/composición y clases/métodos `final`):

* **`com.sakila.models`**: Clase padre abstracta `Entity` y entidades concretas `final` (`Country`, `City`, `Address`, `Customer`, `Film`, `Inventory`, `Rental`, `Payment`) con agregación de objetos para representar las llaves foráneas.
* **`com.sakila.data`**: Interfaz genérica `iDatapost<T>`, clase padre abstracta híbrida `DataContext<T>` (con operaciones CRUD marcadas como `final` y soporte de borrado lógico) y repositorios concretos `final` (`CustomerData`, `FilmData`, `RentalData`, `PaymentData`, etc.).
* **`com.sakila.controllers`**: Controladores MVC (`CustomerController`, `FilmController`, `RentalController`) que gestionan colecciones (`List<T>`) y reglas de negocio.
* **`com.sakila.reports`**: Módulo de inteligencia de negocios (`ReportService`) que calcula métricas estadísticas mediante `HashMap`, análisis de antigüedad (*aging*) de rentas pendientes de devolución y exportación de datos a **CSV** y **JSON**.
* **`com.sakila.utils`**: Gestión de conexión Singleton a MySQL (`DatabaseConnection`) y validaciones de entrada mediante expresiones regulares (`ValidatorUtil`).
* **`com.sakila.views`**: Interfaz interactiva por consola (`MainApp`) con control integral de excepciones.



## Autor
* **Estudiante:** Walter Romero (100416273)
* **Asignatura:** INF514 - Programación II 
* **Docente:** Silverio Del Orbe

