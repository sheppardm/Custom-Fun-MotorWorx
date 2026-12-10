package com.example.customfunmotoworxapp.data;

public class VinDecoderHelper {

    public static boolean isVinActive(String vin) {
        if (vin == null || vin.trim().isEmpty()) {
            return false;
        }
        String cleanVin = vin.trim().toUpperCase();
        // Simple valid VIN check (length >= 11, standard 17 chars) and not dummy "INACTIVE"
        if (cleanVin.contains("INACTIVE") || cleanVin.contains("NONE") || cleanVin.length() < 11) {
            return false;
        }
        return true;
    }

    public static String getManufacturerUrl(String vin, String make) {
        if (!isVinActive(vin)) {
            return null;
        }
        String cleanVin = vin.trim().toUpperCase();
        if (make != null) {
            String cleanMake = make.trim().toLowerCase();
            if (cleanMake.contains("yamaha")) {
                return "https://www.yamahamotorsports.com/vin-lookup?vin=" + cleanVin;
            } else if (cleanMake.contains("ktm")) {
                return "https://www.ktm.com/en-us/service/vin-check.html?vin=" + cleanVin;
            } else if (cleanMake.contains("honda")) {
                return "https://powersports.honda.com/recalls?vin=" + cleanVin;
            } else if (cleanMake.contains("kawasaki")) {
                return "https://www.kawasaki.com/en-us/owner-center/recalls?vin=" + cleanVin;
            } else if (cleanMake.contains("harley")) {
                return "https://www.harley-davidson.com/us/en/owners/service-recalls.html?vin=" + cleanVin;
            }
        }
        return "https://vpic.nhtsa.dot.gov/decoder/Decoder?vin=" + cleanVin;
    }
}