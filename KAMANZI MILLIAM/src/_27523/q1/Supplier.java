// File: Supplier.java
package _27523.q1;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone; // 10 digits

    public Supplier(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        setSupplierName(supplierName);
        setSupplierEmail(supplierEmail);
        setSupplierPhone(supplierPhone);
    }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) {
        if (supplierName == null || supplierName.trim().isEmpty()) throw new IllegalArgumentException("supplierName required");
        this.supplierName = supplierName;
    }

    public String getSupplierEmail() { return supplierEmail; }
    public void setSupplierEmail(String supplierEmail) {
        if (supplierEmail == null || !Pattern.matches("^[\\w-.]+@[\\w-]+\\.[A-Za-z]{2,}$", supplierEmail))
            throw new IllegalArgumentException("invalid email");
        this.supplierEmail = supplierEmail;
    }

    public String getSupplierPhone() { return supplierPhone; }
    public void setSupplierPhone(String supplierPhone) {
        if (supplierPhone == null || !Pattern.matches("\\d{10}", supplierPhone))
            throw new IllegalArgumentException("supplierPhone must be 10 digits");
        this.supplierPhone = supplierPhone;
    }

    @Override
    public String toString() {
        return "Supplier{" + supplierName + ", " + supplierEmail + ", phone=" + supplierPhone + "}";
    }
}
