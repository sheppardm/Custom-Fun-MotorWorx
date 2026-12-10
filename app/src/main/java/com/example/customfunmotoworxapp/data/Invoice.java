package com.example.customfunmotoworxapp.data;

public class Invoice {
    private long id;
    private long projectId;
    private long profileId;
    private double laborHours;
    private double laborRate;
    private double shopSuppliesRate; // percentage e.g. 0.08 (8%)
    private double partsTotal;
    private double amountPaid;
    private String lastUpdated;

    public Invoice() {
        this.laborHours = 5.0;
        this.laborRate = 95.00;
        this.shopSuppliesRate = 0.08;
        this.partsTotal = 0.0;
        this.amountPaid = 0.0;
        this.lastUpdated = "Today";
    }

    public Invoice(long id, long projectId, long profileId, double laborHours, double laborRate,
                   double shopSuppliesRate, double partsTotal, double amountPaid, String lastUpdated) {
        this.id = id;
        this.projectId = projectId;
        this.profileId = profileId;
        this.laborHours = laborHours;
        this.laborRate = laborRate;
        this.shopSuppliesRate = shopSuppliesRate;
        this.partsTotal = partsTotal;
        this.amountPaid = amountPaid;
        this.lastUpdated = lastUpdated;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProjectId() { return projectId; }
    public void setProjectId(long projectId) { this.projectId = projectId; }

    public long getProfileId() { return profileId; }
    public void setProfileId(long profileId) { this.profileId = profileId; }

    public double getLaborHours() { return laborHours; }
    public void setLaborHours(double laborHours) { this.laborHours = laborHours; }

    public double getLaborRate() { return laborRate; }
    public void setLaborRate(double laborRate) { this.laborRate = laborRate; }

    public double getLaborTotal() { return laborHours * laborRate; }

    public double getShopSuppliesRate() { return shopSuppliesRate; }
    public void setShopSuppliesRate(double shopSuppliesRate) { this.shopSuppliesRate = shopSuppliesRate; }

    public double getShopSuppliesTotal() { return (getLaborTotal() + partsTotal) * shopSuppliesRate; }

    public double getPartsTotal() { return partsTotal; }
    public void setPartsTotal(double partsTotal) { this.partsTotal = partsTotal; }

    public double getProjectedTotalCost() {
        return getLaborTotal() + partsTotal + getShopSuppliesTotal();
    }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public double getBalanceDue() {
        double balance = getProjectedTotalCost() - amountPaid;
        return Math.max(0.0, balance);
    }

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }
}