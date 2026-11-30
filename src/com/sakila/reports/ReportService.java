package com.sakila.reports;

import com.sakila.models.Customer;
import com.sakila.models.Film;
import com.sakila.models.Payment;
import com.sakila.models.Rental;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReportService {

    public Map<String, Object> generateSummaryMetrics(List<Customer> customers, List<Film> films,
                                                      List<Rental> rentals, List<Payment> payments) {
        Map<String, Object> metrics = new HashMap<>();

        long activeCustomers = customers.stream().filter(Customer::isActive).count();
        long inactiveCustomers = customers.size() - activeCustomers;

        double totalRevenue = payments.stream().mapToDouble(Payment::getAmount).sum();
        double avgPayment = payments.isEmpty() ? 0.0 : totalRevenue / payments.size();

        long pendingReturns = rentals.stream().filter(r -> r.getReturnDate() == null).count();

        metrics.put("total_customers", customers.size());
        metrics.put("active_customers", activeCustomers);
        metrics.put("inactive_customers", inactiveCustomers);
        metrics.put("total_films", films.size());
        metrics.put("total_rentals", rentals.size());
        metrics.put("pending_returns", pendingReturns);
        metrics.put("total_revenue", Math.round(totalRevenue * 100.0) / 100.0);
        metrics.put("average_payment", Math.round(avgPayment * 100.0) / 100.0);

        return metrics;
    }

    public Map<String, Integer> calculatePendingRentalsAging(List<Rental> rentals) {
        Map<String, Integer> aging = new HashMap<>();
        aging.put("0_a_30_dias", 0);
        aging.put("31_a_60_dias", 0);
        aging.put("61_a_90_dias", 0);
        aging.put("mas_de_90_dias", 0);

        long nowMillis = System.currentTimeMillis();

        for (Rental r : rentals) {
            if (r.getReturnDate() == null && r.getRentalDate() != null) {
                long days = ChronoUnit.DAYS.between(
                    r.getRentalDate().toInstant(),
                    new java.sql.Timestamp(nowMillis).toInstant()
                );
                if (days <= 30) {
                    aging.put("0_a_30_dias", aging.get("0_a_30_dias") + 1);
                } else if (days <= 60) {
                    aging.put("31_a_60_dias", aging.get("31_a_60_dias") + 1);
                } else if (days <= 90) {
                    aging.put("61_a_90_dias", aging.get("61_a_90_dias") + 1);
                } else {
                    aging.put("mas_de_90_dias", aging.get("mas_de_90_dias") + 1);
                }
            }
        }
        return aging;
    }

    public boolean exportCustomersToCSV(List<Customer> customers, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("customer_id,store_id,first_name,last_name,email,active");
            for (Customer c : customers) {
                writer.printf("%d,%d,%s,%s,%s,%b%n",
                    c.getCustomerId(),
                    c.getStoreId(),
                    c.getFirstName(),
                    c.getLastName(),
                    c.getEmail(),
                    c.isActive()
                );
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean exportMetricsToJSON(Map<String, Object> metrics, Map<String, Integer> aging, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("{");
            writer.println("  \"resumen_general\": {");
            int i = 0;
            for (Map.Entry<String, Object> entry : metrics.entrySet()) {
                String comma = (++i < metrics.size()) ? "," : "";
                writer.println("    \"" + entry.getKey() + "\": " + entry.getValue() + comma);
            }
            writer.println("  },");
            writer.println("  \"aging_rentas_pendientes\": {");
            int j = 0;
            for (Map.Entry<String, Integer> entry : aging.entrySet()) {
                String comma = (++j < aging.size()) ? "," : "";
                writer.println("    \"" + entry.getKey() + "\": " + entry.getValue() + comma);
            }
            writer.println("  }");
            writer.println("}");
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
