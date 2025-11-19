// File: StockManagementApp.java
package _27523.q1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class StockManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Stock Management demo!");

        // Create a StockReport instance (we use placeholder data for chain-construct)
        StockReport report = new StockReport(
                1, LocalDateTime.now(), LocalDateTime.now(),
                "Main Warehouse", "Kigali", "0788000000",
                "Electronics", "ELC",
                "ACME Supplies", "acme@example.com", "0788001111",
                "DefaultProduct", 10.0, 100,
                0, 10,
                LocalDate.now(), 0, "ACME Supplies",
                LocalDate.now(), 0, "Customer",
                LocalDateTime.now(), "Initial report"
        );

        // Add some stock items interactively
        System.out.print("How many distinct products to add? ");
        int n = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < n; i++) {
            try {
                System.out.printf("Product #%d name: ", i + 1);
                String pname = scanner.nextLine().trim();
                System.out.print("Unit price (>0): ");
                double price = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("Stock limit (>=0): ");
                int limit = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Quantity available (>=0): ");
                int qty = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Reorder level (>=0): ");
                int reorder = Integer.parseInt(scanner.nextLine().trim());

                StockItem si = new StockItem(
                        100 + i, LocalDateTime.now(), LocalDateTime.now(),
                        "Main Warehouse", "Kigali", "0788000000",
                        "Electronics", "ELC", "ACME Supplies", "acme@example.com", "0788001111",
                        pname, price, limit, qty, reorder
                );
                report.addStockItem(si);

                // Optionally make a purchase for this product
                System.out.print("Do you want to record a purchase for this product? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                    System.out.print("Purchased quantity (>0): ");
                    int pqty = Integer.parseInt(scanner.nextLine().trim());
                    Purchase p = new Purchase(
                            200 + i, LocalDateTime.now(), LocalDateTime.now(),
                            "Main Warehouse", "Kigali", "0788000000",
                            "Electronics", "ELC", "ACME Supplies", "acme@example.com", "0788001111",
                            pname, price, limit, qty, reorder,
                            LocalDate.now(), pqty, "ACME Supplies"
                    );
                    report.addPurchase(p);
                }

                // Optionally record a sale
                System.out.print("Do you want to record a sale for this product? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                    System.out.print("Sold quantity (>0): ");
                    int sqty = Integer.parseInt(scanner.nextLine().trim());
                    Sale s = new Sale(
                            300 + i, LocalDateTime.now(), LocalDateTime.now(),
                            "Main Warehouse", "Kigali", "0788000000",
                            "Electronics", "ELC", "ACME Supplies", "acme@example.com", "0788001111",
                            pname, price, limit, qty, reorder,
                            LocalDate.now(), 0, "ACME Supplies",
                            LocalDate.now(), sqty, "Buyer"
                    );
                    report.addSale(s);
                }

            } catch (Exception ex) {
                System.out.println("Error adding product: " + ex.getMessage());
                i--; // allow re-try for this index
            }
        }

        System.out.println("\nGenerating report...\n");
        System.out.println(report.generateReport());
        scanner.close();
    }
}
