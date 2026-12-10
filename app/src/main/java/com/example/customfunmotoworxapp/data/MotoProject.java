package com.example.customfunmotoworxapp.data;

public class MotoProject {
    private long id;
    private long profileId;
    private int year;
    private String make;
    private String model;
    private String vin;
    private boolean isVinActive;
    private String manufacturerUrl;
    private ColorOption currentColor;
    private ColorOption completedColor;
    private String status; // "In Progress", "Completed"
    private String workmanshipWarranty; // e.g. "90-Day Shop Guarantee"

    public MotoProject() {
        this.currentColor = new ColorOption("Factory Slate", "#2D3039", "MATTE", true);
        this.completedColor = new ColorOption("Custom Orange", "#FF6B00", "GLOSS", false);
        this.status = "In Progress";
        this.workmanshipWarranty = "90-Day Shop Workmanship Guarantee";
    }

    public MotoProject(long id, long profileId, int year, String make, String model, String vin,
                       boolean isVinActive, String manufacturerUrl, ColorOption currentColor,
                       ColorOption completedColor, String status, String workmanshipWarranty) {
        this.id = id;
        this.profileId = profileId;
        this.year = year;
        this.make = make;
        this.model = model;
        this.vin = vin;
        this.isVinActive = isVinActive;
        this.manufacturerUrl = manufacturerUrl;
        this.currentColor = currentColor;
        this.completedColor = completedColor;
        this.status = status;
        this.workmanshipWarranty = workmanshipWarranty;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProfileId() { return profileId; }
    public void setProfileId(long profileId) { this.profileId = profileId; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getTitle() {
        return year + " " + make + " " + model;
    }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }

    public boolean isVinActive() { return isVinActive; }
    public void setVinActive(boolean vinActive) { isVinActive = vinActive; }

    public String getManufacturerUrl() { return manufacturerUrl; }
    public void setManufacturerUrl(String manufacturerUrl) { this.manufacturerUrl = manufacturerUrl; }

    public ColorOption getCurrentColor() { return currentColor; }
    public void setCurrentColor(ColorOption currentColor) { this.currentColor = currentColor; }

    public ColorOption getCompletedColor() { return completedColor; }
    public void setCompletedColor(ColorOption completedColor) { this.completedColor = completedColor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getWorkmanshipWarranty() { return workmanshipWarranty; }
    public void setWorkmanshipWarranty(String workmanshipWarranty) { this.workmanshipWarranty = workmanshipWarranty; }
}