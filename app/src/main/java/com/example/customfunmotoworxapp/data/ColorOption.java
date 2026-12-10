package com.example.customfunmotoworxapp.data;

public class ColorOption {
    private String colorName;
    private String hexCode;
    private String finishType; // GLOSS, MATTE, METALLIC, CHROMOLY
    private boolean isPreset;

    public ColorOption() {
        this.colorName = "Racing Orange";
        this.hexCode = "#FF6B00";
        this.finishType = "GLOSS";
        this.isPreset = false;
    }

    public ColorOption(String colorName, String hexCode, String finishType, boolean isPreset) {
        this.colorName = colorName;
        this.hexCode = hexCode;
        this.finishType = finishType;
        this.isPreset = isPreset;
    }

    public String getColorName() { return colorName; }
    public void setColorName(String colorName) { this.colorName = colorName; }

    public String getHexCode() { return hexCode; }
    public void setHexCode(String hexCode) { this.hexCode = hexCode; }

    public String getFinishType() { return finishType; }
    public void setFinishType(String finishType) { this.finishType = finishType; }

    public boolean isPreset() { return isPreset; }
    public void setPreset(boolean preset) { isPreset = preset; }

    public String getFormattedDisplay() {
        return colorName + " (" + finishType + ")";
    }
}