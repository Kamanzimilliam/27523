// File: Sale.java
package _27523.q1;

import java.time.LocalDate;

public class Sale extends Purchase {
    private LocalDate saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, java.time.LocalDateTime createdDate, java.time.LocalDateTime updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                java.time.LocalDate purchaseDate, int purchasedQuantity, String supplierNameOverridden,
                LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierNameOverridden);
        setSaleDate(saleDate);
        setSoldQuantity(soldQuantity);
        setCustomerName(customerName);
    }

    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) {
        if (saleDate == null) throw new IllegalArgumentException("saleDate cannot be null");
        this.saleDate = saleDate;
    }

    public int getSoldQuantity() { return soldQuantity; }
    public void setSoldQuantity(int soldQuantity) {
        if (soldQuantity <= 0) throw new IllegalArgumentException("soldQuantity must be > 0");
        this.soldQuantity = soldQuantity;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) throw new IllegalArgumentException("customerName required");
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Sale{product=" + getProductName() + ", sold=" + soldQuantity + ", date=" + saleDate + ", customer=" + customerName + "}";
    }
}
