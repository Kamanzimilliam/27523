// File: Warehouse.java
package _27523.q1;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber; // 10 digits

    public Warehouse(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        setWarehouseName(warehouseName);
        setLocation(location);
        setContactNumber(contactNumber);
    }

    public String getWarehouseName() { return warehouseName; }
    public void setWarehouseName(String warehouseName) {
        if (warehouseName == null || warehouseName.trim().isEmpty()) throw new IllegalArgumentException("warehouseName required");
        this.warehouseName = warehouseName;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) throw new IllegalArgumentException("location required");
        this.location = location;
    }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !Pattern.matches("\\d{10}", contactNumber))
            throw new IllegalArgumentException("phone must be 10 digits");
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "Warehouse{" + warehouseName + ", " + location + ", phone=" + contactNumber + "}";
    }
}
