package com.example.customfunmotoworxapp.data;

public class MerchandiseOrder {
    private long id;
    private long profileId;
    private long merchandiseItemId;
    private String itemTitle;
    private String manufacturerName;
    private String selectedSize;
    private String selectedColor;
    private int quantity;
    private double totalPrice;
    private String orderDate;
    private String shippingAddress;
    private String status; // Pending, Shipped, Delivered

    public MerchandiseOrder() {
        this.status = "Pending";
        this.quantity = 1;
    }

    public MerchandiseOrder(long id, long profileId, long merchandiseItemId, String itemTitle,
                            String manufacturerName, String selectedSize, String selectedColor,
                            int quantity, double totalPrice, String orderDate, String shippingAddress,
                            String status) {
        this.id = id;
        this.profileId = profileId;
        this.merchandiseItemId = merchandiseItemId;
        this.itemTitle = itemTitle;
        this.manufacturerName = manufacturerName;
        this.selectedSize = selectedSize;
        this.selectedColor = selectedColor;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
        this.shippingAddress = shippingAddress;
        this.status = status;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProfileId() { return profileId; }
    public void setProfileId(long profileId) { this.profileId = profileId; }

    public long getMerchandiseItemId() { return merchandiseItemId; }
    public void setMerchandiseItemId(long merchandiseItemId) { this.merchandiseItemId = merchandiseItemId; }

    public String getItemTitle() { return itemTitle; }
    public void setItemTitle(String itemTitle) { this.itemTitle = itemTitle; }

    public String getManufacturerName() { return manufacturerName; }
    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public String getSelectedSize() { return selectedSize; }
    public void setSelectedSize(String selectedSize) { this.selectedSize = selectedSize; }

    public String getSelectedColor() { return selectedColor; }
    public void setSelectedColor(String selectedColor) { this.selectedColor = selectedColor; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}