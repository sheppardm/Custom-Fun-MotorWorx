package com.example.customfunmotoworxapp.data;

import java.util.ArrayList;
import java.util.List;

public class VendorCatalogService {

    public static List<PartItem> getSampleVendorCatalog() {
        List<PartItem> list = new ArrayList<>();

        list.add(new PartItem(0, 0, "YOSH-R77-TITAN", "Yoshimura R&D",
                "Full Titanium Race Exhaust System", 1199.99, 1, "NEW", "THIRD_PARTY_VENDOR", "2-Year Limited Yoshimura Warranty"));

        list.add(new PartItem(0, 0, "BREMBO-M4-CALIPER", "Brembo Racing",
                "Monoblock Front Radial Brake Caliper Set", 849.50, 1, "NEW", "THIRD_PARTY_VENDOR", "1-Year Brembo Racing Warranty"));

        list.add(new PartItem(0, 0, "PROTAPER-EVO-BAR", "ProTaper",
                "EVO 1-1/8 Handlebar Conversion & Billet Clamps", 149.99, 1, "NEW", "THIRD_PARTY_VENDOR", "Lifetime ProTaper Guarantee"));

        list.add(new PartItem(0, 0, "DUNLOP-Q5-PAIR", "Dunlop Tires",
                "Sportmax Q5 Hypersport Tire Set (120/70 & 180/55)", 429.00, 1, "NEW", "THIRD_PARTY_VENDOR", "Dunlop Factory Workmanship Warranty"));

        list.add(new PartItem(0, 0, "GALFER-WAVE-ROTOR", "Galfer Performance",
                "Floating Wave Front Brake Rotors (Pair)", 398.00, 1, "NEW", "THIRD_PARTY_VENDOR", "1-Year Galfer Performance Warranty"));

        list.add(new PartItem(0, 0, "OEM-YAM-FAIRING", "Yamaha OEM Factory",
                "Upper Front Cowling & Windscreen Assembly", 285.00, 1, "USED_EXCELLENT", "OEM_MANUFACTURER", "OEM Factory Replacement Part"));

        list.add(new PartItem(0, 0, "OEM-KTM-RADIATOR", "KTM OEM Factory",
                "Aluminum Dual Radiator Assembly", 220.00, 1, "USED_GOOD", "OEM_MANUFACTURER", "Tested Good OEM Factory Component"));

        return list;
    }
}