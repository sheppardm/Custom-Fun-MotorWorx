package com.example.customfunmotoworxapp.data;

public class MerchandiseItem {
    private long id;
    private String manufacturerName;
    private String title;
    private String category; // SAFETY_GEAR, HELMET, JACKET, BOOTS, ARMOR, ACCESSORY
    private String description;
    private double price;
    private String sizesAvailable;
    private String colorsAvailable;
    private String manufacturerDirectUrl;
    private boolean inStock;

    public MerchandiseItem() {
        this.inStock = true;
    }

    public MerchandiseItem(long id, String manufacturerName, String title, String category,
                           String description, double price, String sizesAvailable,
                           String colorsAvailable, String manufacturerDirectUrl, boolean inStock) {
        this.id = id;
        this.manufacturerName = manufacturerName;
        this.title = title;
        this.category = category;
        this.description = description;
        this.price = price;
        this.sizesAvailable = sizesAvailable;
        this.colorsAvailable = colorsAvailable;
        this.manufacturerDirectUrl = manufacturerDirectUrl;
        this.inStock = inStock;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getManufacturerName() { return manufacturerName; }
    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSizesAvailable() { return sizesAvailable; }
    public void setSizesAvailable(String sizesAvailable) { this.sizesAvailable = sizesAvailable; }

    public String getColorsAvailable() { return colorsAvailable; }
    public void setColorsAvailable(String colorsAvailable) { this.colorsAvailable = colorsAvailable; }

    public String getManufacturerDirectUrl() { return manufacturerDirectUrl; }
    public void setManufacturerDirectUrl(String manufacturerDirectUrl) { this.manufacturerDirectUrl = manufacturerDirectUrl; }

    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }
}