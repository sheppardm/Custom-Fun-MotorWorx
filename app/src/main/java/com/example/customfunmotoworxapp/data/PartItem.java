package com.example.customfunmotoworxapp.data;

public class PartItem {
    private long id;
    private long projectId;
    private String partNumber;
    private String vendorName;
    private String description;
    private double price;
    private int quantity;
    private String condition; // NEW, USED
    private String partSource; // OEM_MANUFACTURER, THIRD_PARTY_VENDOR
    private String manufacturerWarranty;

    public PartItem() {
        this.condition = "NEW";
        this.partSource = "THIRD_PARTY_VENDOR";
        this.quantity = 1;
        this.manufacturerWarranty = "1-Year Limited Manufacturer Warranty";
    }

    public PartItem(long id, long projectId, String partNumber, String vendorName,
                    String description, double price, int quantity, String condition,
                    String partSource, String manufacturerWarranty) {
        this.id = id;
        this.projectId = projectId;
        this.partNumber = partNumber;
        this.vendorName = vendorName;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.condition = condition;
        this.partSource = partSource;
        this.manufacturerWarranty = manufacturerWarranty;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProjectId() { return projectId; }
    public void setProjectId(long projectId) { this.projectId = projectId; }

    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return price * quantity; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getPartSource() { return partSource; }
    public void setPartSource(String partSource) { this.partSource = partSource; }

    public String getManufacturerWarranty() { return manufacturerWarranty; }
    public void setManufacturerWarranty(String manufacturerWarranty) { this.manufacturerWarranty = manufacturerWarranty; }
}