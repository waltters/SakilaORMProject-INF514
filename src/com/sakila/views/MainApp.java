package com.sakila.views;

import com.sakila.controllers.CustomerController;
import com.sakila.controllers.FilmController;
import com.sakila.controllers.RentalController;
import com.sakila.models.Customer;
import com.sakila.models.Film;
import com.sakila.reports.ReportService;
import com.sakila.utils.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public final class MainApp {

    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection();
             Scanner scanner = new Scanner(System.in)) {

            CustomerController customerCtrl = new CustomerController(conn);
            FilmController filmCtrl = new FilmController(conn);
            RentalController rentalCtrl = new RentalController(conn);
            ReportService reportService = new ReportService();

            int option = -1;
            do {
                try {
                    System.out.println("\n=== SAKILA ORM DATA MANAGER ===");
                    System.out.println("1. Gestion de Clientes (CRUD)");
                    System.out.println("2. Gestion de Peliculas (CRUD)");
                    System.out.println("3. Registrar Renta y Pago");
                    System.out.println("4. Registrar Devolucion de Pelicula");
                    System.out.println("5. Reportes, Estadisticas y Exportacion (CSV / JSON)");
                    System.out.println("0. Salir");
                    System.out.print("Seleccione una opcion: ");
                    option = Integer.parseInt(scanner.nextLine());

                    switch (option) {
                        case 1 -> menuClientes(scanner, customerCtrl);
                        case 2 -> menuPeliculas(scanner, filmCtrl);
                        case 3 -> {
                            System.out.print("ID Inventario: ");
                            int invId = Integer.parseInt(scanner.nextLine());
                            System.out.print("ID Cliente: ");
                            int custId = Integer.parseInt(scanner.nextLine());
                            System.out.print("ID Staff (1 o 2): ");
                            int staffId = Integer.parseInt(scanner.nextLine());
                            System.out.print("Monto a pagar: ");
                            double amount = Double.parseDouble(scanner.nextLine());
                            boolean ok = rentalCtrl.registerRental(invId, custId, staffId, amount);
                            System.out.println(ok ? "Renta y pago registrados." : "Error al registrar renta.");
                        }
                        case 4 -> {
                            System.out.print("ID de Renta a devolver: ");
                            int rentalId = Integer.parseInt(scanner.nextLine());
                            boolean ok = rentalCtrl.registerReturn(rentalId);
                            System.out.println(ok ? "Devolucion registrada." : "Error o renta ya devuelta.");
                        }
                        case 5 -> menuReportes(customerCtrl, filmCtrl, rentalCtrl, reportService);
                        case 0 -> System.out.println("Cerrando sistema...");
                        default -> System.out.println("Opcion invalida.");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Entrada invalida: debe ingresar un valor numerico.");
                } catch (Exception e) {
                    System.err.println("Error inesperado en la operacion: " + e.getMessage());
                }
            } while (option != 0);

        } catch (SQLException e) {
            System.err.println("Error critico de conexion con MySQL Sakila: " + e.getMessage());
        }
    }

    private static void menuClientes(Scanner sc, CustomerController ctrl) {
        System.out.println("\n--- CLIENTES ---");
        System.out.println("1. Listar ultimos 10 clientes");
        System.out.println("2. Buscar cliente por ID");
        System.out.println("3. Buscar cliente por Apellido");
        System.out.println("4. Crear nuevo cliente");
        System.out.println("5. Actualizar cliente");
        System.out.println("6. Desactivar cliente (Borrado logico)");
        System.out.print("Opcion: ");
        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                List<Customer> list = ctrl.getAllCustomers();
                list.stream().skip(Math.max(0, list.size() - 10)).forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("ID Cliente: ");
                Customer c = ctrl.findById(Integer.parseInt(sc.nextLine()));
                System.out.println(c != null ? c : "No encontrado.");
            }
            case 3 -> {
                System.out.print("Apellido: ");
                ctrl.searchByLastName(sc.nextLine()).forEach(System.out::println);
            }
            case 4 -> {
                System.out.print("Store ID (1 o 2): ");
                int storeId = Integer.parseInt(sc.nextLine());
                System.out.print("Nombre: ");
                String fn = sc.nextLine();
                System.out.print("Apellido: ");
                String ln = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Address ID (ej. 5): ");
                int addrId = Integer.parseInt(sc.nextLine());
                System.out.println(ctrl.createCustomer(storeId, fn, ln, email, addrId)
                        ? "Cliente creado." : "Error de validacion o datos.");
            }
            case 5 -> {
                System.out.print("ID Cliente: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Nuevo Nombre: ");
                String fn = sc.nextLine();
                System.out.print("Nuevo Apellido: ");
                String ln = sc.nextLine();
                System.out.print("Nuevo Email: ");
                String email = sc.nextLine();
                System.out.println(ctrl.updateCustomer(id, fn, ln, email)
                        ? "Cliente actualizado." : "No se pudo actualizar.");
            }
            case 6 -> {
                System.out.print("ID Cliente a desactivar: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.println(ctrl.deactivateCustomer(id)
                        ? "Cliente marcado como inactivo." : "Error al desactivar.");
            }
            default -> System.out.println("Subopcion invalida.");
        }
    }

    private static void menuPeliculas(Scanner sc, FilmController ctrl) {
        System.out.println("\n--- PELICULAS ---");
        System.out.println("1. Listar primeras 10 peliculas");
        System.out.println("2. Buscar por titulo");
        System.out.println("3. Crear pelicula");
        System.out.println("4. Actualizar tarifa de renta");
        System.out.print("Opcion: ");
        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> ctrl.getAllFilms().stream().limit(10).forEach(System.out::println);
            case 2 -> {
                System.out.print("Titulo: ");
                ctrl.searchByTitle(sc.nextLine()).forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("Titulo: ");
                String title = sc.nextLine();
                System.out.print("Descripcion: ");
                String desc = sc.nextLine();
                System.out.print("Ano lanzamiento: ");
                int year = Integer.parseInt(sc.nextLine());
                System.out.print("Tarifa renta: ");
                double rate = Double.parseDouble(sc.nextLine());
                System.out.println(ctrl.createFilm(title, desc, year, 1, 3, rate, 120, 19.99, "PG")
                        ? "Pelicula registrada." : "Error al registrar.");
            }
            case 4 -> {
                System.out.print("ID Pelicula: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Nueva tarifa: ");
                double rate = Double.parseDouble(sc.nextLine());
                System.out.println(ctrl.updateFilmRate(id, rate)
                        ? "Tarifa actualizada." : "Error al actualizar.");
            }
            default -> System.out.println("Subopcion invalida.");
        }
    }

    private static void menuReportes(CustomerController cCtrl, FilmController fCtrl,
                                     RentalController rCtrl, ReportService rService) {
        List<Customer> customers = cCtrl.getAllCustomers();
        List<Film> films = fCtrl.getAllFilms();
        var rentals = rCtrl.getAllRentals();
        var payments = rCtrl.getAllPayments();

        Map<String, Object> summary = rService.generateSummaryMetrics(customers, films, rentals, payments);
        Map<String, Integer> aging = rService.calculatePendingRentalsAging(rentals);

        System.out.println("\n--- ESTADISTICAS GENERALES ---");
        summary.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println("\n--- AGING RENTAS PENDIENTES ---");
        aging.forEach((k, v) -> System.out.println(k + ": " + v));

        boolean csvOk = rService.exportCustomersToCSV(customers, "clientes_sakila.csv");
        boolean jsonOk = rService.exportMetricsToJSON(summary, aging, "reporte_sakila.json");

        System.out.println(csvOk ? "Exportado: clientes_sakila.csv" : "Error exportando CSV");
        System.out.println(jsonOk ? "Exportado: reporte_sakila.json" : "Error exportando JSON");
    }
}
