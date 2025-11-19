// File: Inventory.java
package _27523.q1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Inventory extends Sale {
    private List<StockItem> stockItems = new ArrayList<>();
    private List<Purchase> purchases = new ArrayList<>();
    private List<Sale> sales = new ArrayList<>();

    public Inventory(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     LocalDate purchaseDate, int purchasedQuantity, String supplierNameOverridden,
                     LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierNameOverridden,
                saleDate, soldQuantity, customerName);
    }

    public void addStockItem(StockItem item) {
        stockItems.add(item);
    }
    public List<StockItem> getStockItems() { return stockItems; }

    public void addPurchase(Purchase p) {
        purchases.add(p);
        // update corresponding stockItem if exists
        for (StockItem si : stockItems) {
            if (si.getProductName().equalsIgnoreCase(p.getProductName())) {
                si.setQuantityAvailable(si.getQuantityAvailable() + p.getPurchasedQuantity());
                return;
            }
        }
        // if not exist, create a new StockItem from purchase minimal data
        StockItem newItem = new StockItem(p.getId(), LocalDateTime.now(), LocalDateTime.now(),
                "Unknown", "Unknown", "0000000000",
                "Unknown", "UNK", p.getSupplierNameOverridden(), "unknown@example.com", "0000000000",
                p.getProductName(), p.getUnitPrice(), p.getStockLimit(), p.getPurchasedQuantity(), 0);
        stockItems.add(newItem);
    }

    public void addSale(Sale s) {
        sales.add(s);
        for (StockItem si : stockItems) {
            if (si.getProductName().equalsIgnoreCase(s.getProductName())) {
                int remaining = si.getQuantityAvailable() - s.getSoldQuantity();
                if (remaining < 0) remaining = 0;
                si.setQuantityAvailable(remaining);
                return;
            }
        }
    }

    public double totalStockValue() {
        double total = 0;
        for (StockItem si : stockItems) total += si.getQuantityAvailable() * si.getUnitPrice();
        return total;
    }

    public int totalItemsCount() {
        int sum = 0;
        for (StockItem si : stockItems) sum += si.getQuantityAvailable();
        return sum;
    }

    public int totalSoldQuantity() {
        int sum = 0;
        for (Sale s : sales) sum += s.getSoldQuantity();
        return sum;
    }

    public List<Purchase> getPurchases() { return purchases; }
    public List<Sale> getSales() { return sales; }
}
