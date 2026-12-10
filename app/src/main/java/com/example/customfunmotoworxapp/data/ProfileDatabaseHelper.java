package com.example.customfunmotoworxapp.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class ProfileDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "custom_fun_motoworx.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_PROJECTS = "projects";
    private static final String TABLE_PARTS = "parts";
    private static final String TABLE_INVOICES = "invoices";
    private static final String TABLE_MERCHANDISE = "merchandise_items";
    private static final String TABLE_MERCH_ORDERS = "merchandise_orders";
    private static final String TABLE_CHAT = "chat_messages";
    private static final String TABLE_PAYMENTS = "payment_transactions";

    public ProfileDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users Table
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE, " +
                "password TEXT, " +
                "firstName TEXT, " +
                "lastName TEXT, " +
                "email TEXT, " +
                "phone TEXT, " +
                "homeAddress TEXT, " +
                "shippingAddress TEXT, " +
                "avatarColorHex TEXT, " +
                "selectedLogoOption INTEGER DEFAULT 1)");

        // Create Projects Table
        db.execSQL("CREATE TABLE " + TABLE_PROJECTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "profileId INTEGER, " +
                "year INTEGER, " +
                "make TEXT, " +
                "model TEXT, " +
                "vin TEXT, " +
                "isVinActive INTEGER, " +
                "manufacturerUrl TEXT, " +
                "currentColorName TEXT, " +
                "currentColorHex TEXT, " +
                "currentColorFinish TEXT, " +
                "completedColorName TEXT, " +
                "completedColorHex TEXT, " +
                "completedColorFinish TEXT, " +
                "status TEXT, " +
                "workmanshipWarranty TEXT)");

        // Create Parts Table
        db.execSQL("CREATE TABLE " + TABLE_PARTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "projectId INTEGER, " +
                "partNumber TEXT, " +
                "vendorName TEXT, " +
                "description TEXT, " +
                "price REAL, " +
                "quantity INTEGER, " +
                "condition TEXT, " +
                "partSource TEXT, " +
                "manufacturerWarranty TEXT)");

        // Create Invoices Table
        db.execSQL("CREATE TABLE " + TABLE_INVOICES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "projectId INTEGER, " +
                "profileId INTEGER, " +
                "laborHours REAL, " +
                "laborRate REAL, " +
                "shopSuppliesRate REAL, " +
                "partsTotal REAL, " +
                "amountPaid REAL, " +
                "lastUpdated TEXT)");

        // Create Merchandise Items Table
        db.execSQL("CREATE TABLE " + TABLE_MERCHANDISE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "manufacturerName TEXT, " +
                "title TEXT, " +
                "category TEXT, " +
                "description TEXT, " +
                "price REAL, " +
                "sizesAvailable TEXT, " +
                "colorsAvailable TEXT, " +
                "manufacturerDirectUrl TEXT, " +
                "inStock INTEGER)");

        // Create Merchandise Orders Table
        db.execSQL("CREATE TABLE " + TABLE_MERCH_ORDERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "profileId INTEGER, " +
                "merchandiseItemId INTEGER, " +
                "itemTitle TEXT, " +
                "manufacturerName TEXT, " +
                "selectedSize TEXT, " +
                "selectedColor TEXT, " +
                "quantity INTEGER, " +
                "totalPrice REAL, " +
                "orderDate TEXT, " +
                "shippingAddress TEXT, " +
                "status TEXT)");

        // Create Chat Table
        db.execSQL("CREATE TABLE " + TABLE_CHAT + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "projectId INTEGER, " +
                "profileId INTEGER, " +
                "senderName TEXT, " +
                "senderType TEXT, " +
                "text TEXT, " +
                "timestamp TEXT, " +
                "messageType TEXT, " +
                "approvalStatus TEXT, " +
                "itemTitle TEXT, " +
                "itemDetails TEXT, " +
                "itemPrice REAL)");

        // Create Payments Table
        db.execSQL("CREATE TABLE " + TABLE_PAYMENTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "profileId INTEGER, " +
                "projectId INTEGER, " +
                "invoiceId INTEGER, " +
                "amount REAL, " +
                "paymentMethod TEXT, " +
                "transactionDate TEXT, " +
                "status TEXT, " +
                "referenceNumber TEXT)");

        // Seed Sample Data
        seedInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROJECTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PARTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MERCHANDISE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MERCH_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHAT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAYMENTS);
        onCreate(db);
    }

    private void seedInitialData(SQLiteDatabase db) {
        // Demo User 1
        ContentValues userVal = new ContentValues();
        userVal.put("username", "rider_pro");
        userVal.put("password", "password123");
        userVal.put("firstName", "Alex");
        userVal.put("lastName", "Rider");
        userVal.put("email", "alex.rider@motoworx.com");
        userVal.put("phone", "(555) 019-2834");
        userVal.put("homeAddress", "742 Evergreen Terrace, Springfield");
        userVal.put("shippingAddress", "742 Evergreen Terrace, Springfield");
        userVal.put("avatarColorHex", "#FF6B00");
        userVal.put("selectedLogoOption", 1);
        long userId = db.insert(TABLE_USERS, null, userVal);

        // Demo Project 1
        ContentValues projVal = new ContentValues();
        projVal.put("profileId", userId);
        projVal.put("year", 2023);
        projVal.put("make", "Yamaha");
        projVal.put("model", "YZF-R6 Factory Spec");
        projVal.put("vin", "JYAR6000001293841");
        projVal.put("isVinActive", 1);
        projVal.put("manufacturerUrl", "https://www.yamahamotorsports.com/vin-lookup?vin=JYAR6000001293841");
        projVal.put("currentColorName", "Factory Metallic Blue");
        projVal.put("currentColorHex", "#0022AA");
        projVal.put("currentColorFinish", "METALLIC");
        projVal.put("completedColorName", "Custom Apex Orange");
        projVal.put("completedColorHex", "#FF6B00");
        projVal.put("completedColorFinish", "GLOSS");
        projVal.put("status", "In Progress");
        projVal.put("workmanshipWarranty", "1-Year Full Shop Workmanship Guarantee");
        long projId = db.insert(TABLE_PROJECTS, null, projVal);

        // Demo Parts
        ContentValues part1 = new ContentValues();
        part1.put("projectId", projId);
        part1.put("partNumber", "YOSH-R77-TITAN");
        part1.put("vendorName", "Yoshimura R&D");
        part1.put("description", "Full Titanium Race Exhaust System");
        part1.put("price", 1199.99);
        part1.put("quantity", 1);
        part1.put("condition", "NEW");
        part1.put("partSource", "THIRD_PARTY_VENDOR");
        part1.put("manufacturerWarranty", "2-Year Limited Yoshimura Warranty");
        db.insert(TABLE_PARTS, null, part1);

        ContentValues part2 = new ContentValues();
        part2.put("projectId", projId);
        part2.put("partNumber", "BREMBO-M4-CALIPER");
        part2.put("vendorName", "Brembo Racing");
        part2.put("description", "Monoblock Front Brake Caliper Kit");
        part2.put("price", 849.50);
        part2.put("quantity", 1);
        part2.put("condition", "NEW");
        part2.put("partSource", "THIRD_PARTY_VENDOR");
        part2.put("manufacturerWarranty", "1-Year Brembo Warranty");
        db.insert(TABLE_PARTS, null, part2);

        // Demo Invoice
        ContentValues invVal = new ContentValues();
        invVal.put("projectId", projId);
        invVal.put("profileId", userId);
        invVal.put("laborHours", 6.5);
        invVal.put("laborRate", 95.00);
        invVal.put("shopSuppliesRate", 0.08);
        invVal.put("partsTotal", 2049.49);
        invVal.put("amountPaid", 500.00);
        invVal.put("lastUpdated", "Today");
        db.insert(TABLE_INVOICES, null, invVal);

        // Seed Safety Gear Merchandise Items
        seedMerchandiseItems(db);

        // Seed Initial Chat Messages
        ContentValues chat1 = new ContentValues();
        chat1.put("projectId", projId);
        chat1.put("profileId", userId);
        chat1.put("senderName", "MotoWorx Specialist");
        chat1.put("senderType", "SPECIALIST");
        chat1.put("text", "Welcome to Custom Fun MotorWorx! Your Yamaha R6 project is currently in disassembly. Check the proposal card below for performance air filter upgrade.");
        chat1.put("timestamp", "10:15 AM");
        chat1.put("messageType", "TEXT");
        chat1.put("approvalStatus", "APPROVED");
        db.insert(TABLE_CHAT, null, chat1);

        ContentValues chat2 = new ContentValues();
        chat2.put("projectId", projId);
        chat2.put("profileId", userId);
        chat2.put("senderName", "MotoWorx Specialist");
        chat2.put("senderType", "SPECIALIST");
        chat2.put("text", "Proposed Change: High-Flow K&N Performance Air Filter Installation");
        chat2.put("timestamp", "10:16 AM");
        chat2.put("messageType", "APPROVAL_REQUEST");
        chat2.put("approvalStatus", "PENDING");
        chat2.put("itemTitle", "K&N High-Flow Air Filter Kit");
        chat2.put("itemDetails", "Increases air intake velocity by 12%. Includes 1-Year K&N Warranty.");
        chat2.put("itemPrice", 89.95);
        db.insert(TABLE_CHAT, null, chat2);
    }

    private void seedMerchandiseItems(SQLiteDatabase db) {
        insertMerch(db, "Alpinestars", "Supertech R10 Helmet", "HELMET",
                "ECE 22.06 FIM Homologated Full Face Carbon Racing Helmet", 999.95, "S, M, L, XL", "Carbon Black, Gloss Red", "https://www.alpinestars.com", 1);
        insertMerch(db, "Dainese", "Misano 3 D-Air Leather Suit", "SAFETY_GEAR",
                "Professional Track Suit with Integrated D-Air Airbag System", 2499.00, "48, 50, 52, 54, 56", "Black/Red/White", "https://www.dainese.com", 1);
        insertMerch(db, "Shoei", "X-Fifteen Marquez Replica Helmet", "HELMET",
                "Aerodynamic Track Helmet Developed in MotoGP Wind Tunnels", 899.99, "XS, S, M, L, XL", "Marquez Racing Blue/Orange", "https://shoei-helmets.com", 1);
        insertMerch(db, "Sidi", "Rex Air Racing Boots", "BOOTS",
                "Professional Track Boots with Techno-3 Push Adjusters and Ankle Support", 549.99, "41, 42, 43, 44, 45", "White/Black, Matte Black", "https://www.sidi.com", 1);
        insertMerch(db, "Fox Racing", "Titan Pro D3O Armor Jacket", "ARMOR",
                "Full Upper Body Armored Jacket with Impact-Absorbing D3O Pads", 299.95, "S, M, L, XL, XXL", "Stealth Black", "https://www.foxracing.com", 1);
        insertMerch(db, "MotoWorx Apparel", "Custom Factory Pit Crew Hoodie", "ACCESSORY",
                "Premium Heavyweight Fleece Hoodie with Embroidered MotorWorx Logo", 79.99, "S, M, L, XL, XXL", "Racing Orange, Charcoal", "https://motoworx.com", 1);
    }

    private void insertMerch(SQLiteDatabase db, String mfg, String title, String cat, String desc, double price, String sizes, String colors, String url, int stock) {
        ContentValues v = new ContentValues();
        v.put("manufacturerName", mfg);
        v.put("title", title);
        v.put("category", cat);
        v.put("description", desc);
        v.put("price", price);
        v.put("sizesAvailable", sizes);
        v.put("colorsAvailable", colors);
        v.put("manufacturerDirectUrl", url);
        v.put("inStock", stock);
        db.insert(TABLE_MERCHANDISE, null, v);
    }

    // USER CRUD
    public long insertUser(UserProfile user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("username", user.getUsername());
        v.put("password", user.getPassword());
        v.put("firstName", user.getFirstName());
        v.put("lastName", user.getLastName());
        v.put("email", user.getEmail());
        v.put("phone", user.getPhone());
        v.put("homeAddress", user.getHomeAddress());
        v.put("shippingAddress", user.getShippingAddress());
        v.put("avatarColorHex", user.getAvatarColorHex());
        v.put("selectedLogoOption", user.getSelectedLogoOption());
        return db.insert(TABLE_USERS, null, v);
    }

    public UserProfile authenticateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_USERS, null, "username=? AND password=?", new String[]{username, password}, null, null, null);
        UserProfile u = null;
        if (c != null && c.moveToFirst()) {
            u = cursorToUser(c);
            c.close();
        }
        return u;
    }

    public List<UserProfile> getAllUsers() {
        List<UserProfile> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_USERS, null, null, null, null, null, "id ASC");
        if (c != null && c.moveToFirst()) {
            do {
                list.add(cursorToUser(c));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public UserProfile getUserById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_USERS, null, "id=?", new String[]{String.valueOf(id)}, null, null, null);
        UserProfile u = null;
        if (c != null && c.moveToFirst()) {
            u = cursorToUser(c);
            c.close();
        }
        return u;
    }

    public boolean updateUser(UserProfile u) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("firstName", u.getFirstName());
        v.put("lastName", u.getLastName());
        v.put("email", u.getEmail());
        v.put("phone", u.getPhone());
        v.put("homeAddress", u.getHomeAddress());
        v.put("shippingAddress", u.getShippingAddress());
        v.put("avatarColorHex", u.getAvatarColorHex());
        v.put("selectedLogoOption", u.getSelectedLogoOption());
        int rows = db.update(TABLE_USERS, v, "id=?", new String[]{String.valueOf(u.getId())});
        return rows > 0;
    }

    private UserProfile cursorToUser(Cursor c) {
        long id = c.getLong(c.getColumnIndexOrThrow("id"));
        String uname = c.getString(c.getColumnIndexOrThrow("username"));
        String pass = c.getString(c.getColumnIndexOrThrow("password"));
        String fname = c.getString(c.getColumnIndexOrThrow("firstName"));
        String lname = c.getString(c.getColumnIndexOrThrow("lastName"));
        String email = c.getString(c.getColumnIndexOrThrow("email"));
        String phone = c.getString(c.getColumnIndexOrThrow("phone"));
        String home = c.getString(c.getColumnIndexOrThrow("homeAddress"));
        String ship = c.getString(c.getColumnIndexOrThrow("shippingAddress"));
        String avatar = c.getString(c.getColumnIndexOrThrow("avatarColorHex"));
        int logo = c.getInt(c.getColumnIndexOrThrow("selectedLogoOption"));
        return new UserProfile(id, uname, pass, fname, lname, email, phone, home, ship, avatar, logo);
    }

    // PROJECT CRUD
    public long insertProject(MotoProject p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("profileId", p.getProfileId());
        v.put("year", p.getYear());
        v.put("make", p.getMake());
        v.put("model", p.getModel());
        v.put("vin", p.getVin());
        v.put("isVinActive", p.isVinActive() ? 1 : 0);
        v.put("manufacturerUrl", p.getManufacturerUrl());
        v.put("currentColorName", p.getCurrentColor().getColorName());
        v.put("currentColorHex", p.getCurrentColor().getHexCode());
        v.put("currentColorFinish", p.getCurrentColor().getFinishType());
        v.put("completedColorName", p.getCompletedColor().getColorName());
        v.put("completedColorHex", p.getCompletedColor().getHexCode());
        v.put("completedColorFinish", p.getCompletedColor().getFinishType());
        v.put("status", p.getStatus());
        v.put("workmanshipWarranty", p.getWorkmanshipWarranty());
        long projId = db.insert(TABLE_PROJECTS, null, v);

        // Auto create empty invoice
        Invoice inv = new Invoice();
        inv.setProjectId(projId);
        inv.setProfileId(p.getProfileId());
        insertInvoice(inv);
        return projId;
    }

    public List<MotoProject> getProjectsByProfile(long profileId) {
        List<MotoProject> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_PROJECTS, null, "profileId=?", new String[]{String.valueOf(profileId)}, null, null, "id DESC");
        if (c != null && c.moveToFirst()) {
            do {
                list.add(cursorToProject(c));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public MotoProject getProjectById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_PROJECTS, null, "id=?", new String[]{String.valueOf(id)}, null, null, null);
        MotoProject p = null;
        if (c != null && c.moveToFirst()) {
            p = cursorToProject(c);
            c.close();
        }
        return p;
    }

    private MotoProject cursorToProject(Cursor c) {
        long id = c.getLong(c.getColumnIndexOrThrow("id"));
        long profId = c.getLong(c.getColumnIndexOrThrow("profileId"));
        int yr = c.getInt(c.getColumnIndexOrThrow("year"));
        String make = c.getString(c.getColumnIndexOrThrow("make"));
        String model = c.getString(c.getColumnIndexOrThrow("model"));
        String vin = c.getString(c.getColumnIndexOrThrow("vin"));
        boolean active = c.getInt(c.getColumnIndexOrThrow("isVinActive")) == 1;
        String mfgUrl = c.getString(c.getColumnIndexOrThrow("manufacturerUrl"));

        ColorOption curColor = new ColorOption(
                c.getString(c.getColumnIndexOrThrow("currentColorName")),
                c.getString(c.getColumnIndexOrThrow("currentColorHex")),
                c.getString(c.getColumnIndexOrThrow("currentColorFinish")),
                true
        );

        ColorOption compColor = new ColorOption(
                c.getString(c.getColumnIndexOrThrow("completedColorName")),
                c.getString(c.getColumnIndexOrThrow("completedColorHex")),
                c.getString(c.getColumnIndexOrThrow("completedColorFinish")),
                false
        );

        String status = c.getString(c.getColumnIndexOrThrow("status"));
        String warranty = c.getString(c.getColumnIndexOrThrow("workmanshipWarranty"));

        return new MotoProject(id, profId, yr, make, model, vin, active, mfgUrl, curColor, compColor, status, warranty);
    }

    // PART CRUD
    public long insertPart(PartItem part) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("projectId", part.getProjectId());
        v.put("partNumber", part.getPartNumber());
        v.put("vendorName", part.getVendorName());
        v.put("description", part.getDescription());
        v.put("price", part.getPrice());
        v.put("quantity", part.getQuantity());
        v.put("condition", part.getCondition());
        v.put("partSource", part.getPartSource());
        v.put("manufacturerWarranty", part.getManufacturerWarranty());
        long partId = db.insert(TABLE_PARTS, null, v);

        // Recalculate invoice parts total
        recalculateInvoiceParts(part.getProjectId());
        return partId;
    }

    public List<PartItem> getPartsByProject(long projectId) {
        List<PartItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_PARTS, null, "projectId=?", new String[]{String.valueOf(projectId)}, null, null, "id ASC");
        if (c != null && c.moveToFirst()) {
            do {
                long id = c.getLong(c.getColumnIndexOrThrow("id"));
                long projId = c.getLong(c.getColumnIndexOrThrow("projectId"));
                String pNum = c.getString(c.getColumnIndexOrThrow("partNumber"));
                String vendor = c.getString(c.getColumnIndexOrThrow("vendorName"));
                String desc = c.getString(c.getColumnIndexOrThrow("description"));
                double price = c.getDouble(c.getColumnIndexOrThrow("price"));
                int qty = c.getInt(c.getColumnIndexOrThrow("quantity"));
                String cond = c.getString(c.getColumnIndexOrThrow("condition"));
                String source = c.getString(c.getColumnIndexOrThrow("partSource"));
                String warr = c.getString(c.getColumnIndexOrThrow("manufacturerWarranty"));
                list.add(new PartItem(id, projId, pNum, vendor, desc, price, qty, cond, source, warr));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    // INVOICE CRUD
    public long insertInvoice(Invoice inv) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("projectId", inv.getProjectId());
        v.put("profileId", inv.getProfileId());
        v.put("laborHours", inv.getLaborHours());
        v.put("laborRate", inv.getLaborRate());
        v.put("shopSuppliesRate", inv.getShopSuppliesRate());
        v.put("partsTotal", inv.getPartsTotal());
        v.put("amountPaid", inv.getAmountPaid());
        v.put("lastUpdated", inv.getLastUpdated());
        return db.insert(TABLE_INVOICES, null, v);
    }

    public Invoice getInvoiceByProject(long projectId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_INVOICES, null, "projectId=?", new String[]{String.valueOf(projectId)}, null, null, null);
        Invoice inv = null;
        if (c != null && c.moveToFirst()) {
            long id = c.getLong(c.getColumnIndexOrThrow("id"));
            long projId = c.getLong(c.getColumnIndexOrThrow("projectId"));
            long profId = c.getLong(c.getColumnIndexOrThrow("profileId"));
            double hours = c.getDouble(c.getColumnIndexOrThrow("laborHours"));
            double rate = c.getDouble(c.getColumnIndexOrThrow("laborRate"));
            double supplies = c.getDouble(c.getColumnIndexOrThrow("shopSuppliesRate"));
            double parts = c.getDouble(c.getColumnIndexOrThrow("partsTotal"));
            double paid = c.getDouble(c.getColumnIndexOrThrow("amountPaid"));
            String updated = c.getString(c.getColumnIndexOrThrow("lastUpdated"));
            inv = new Invoice(id, projId, profId, hours, rate, supplies, parts, paid, updated);
            c.close();
        }
        return inv;
    }

    public void updateInvoice(Invoice inv) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("laborHours", inv.getLaborHours());
        v.put("laborRate", inv.getLaborRate());
        v.put("shopSuppliesRate", inv.getShopSuppliesRate());
        v.put("partsTotal", inv.getPartsTotal());
        v.put("amountPaid", inv.getAmountPaid());
        v.put("lastUpdated", "Updated Just Now");
        db.update(TABLE_INVOICES, v, "projectId=?", new String[]{String.valueOf(inv.getProjectId())});
    }

    public void recalculateInvoiceParts(long projectId) {
        List<PartItem> parts = getPartsByProject(projectId);
        double total = 0.0;
        for (PartItem p : parts) {
            total += p.getTotalPrice();
        }
        Invoice inv = getInvoiceByProject(projectId);
        if (inv != null) {
            inv.setPartsTotal(total);
            updateInvoice(inv);
        }
    }

    // MERCHANDISE CRUD
    public List<MerchandiseItem> getAllMerchandise() {
        List<MerchandiseItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_MERCHANDISE, null, null, null, null, null, "id ASC");
        if (c != null && c.moveToFirst()) {
            do {
                long id = c.getLong(c.getColumnIndexOrThrow("id"));
                String mfg = c.getString(c.getColumnIndexOrThrow("manufacturerName"));
                String title = c.getString(c.getColumnIndexOrThrow("title"));
                String cat = c.getString(c.getColumnIndexOrThrow("category"));
                String desc = c.getString(c.getColumnIndexOrThrow("description"));
                double price = c.getDouble(c.getColumnIndexOrThrow("price"));
                String sizes = c.getString(c.getColumnIndexOrThrow("sizesAvailable"));
                String colors = c.getString(c.getColumnIndexOrThrow("colorsAvailable"));
                String url = c.getString(c.getColumnIndexOrThrow("manufacturerDirectUrl"));
                boolean stock = c.getInt(c.getColumnIndexOrThrow("inStock")) == 1;
                list.add(new MerchandiseItem(id, mfg, title, cat, desc, price, sizes, colors, url, stock));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public long insertMerchandiseOrder(MerchandiseOrder order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("profileId", order.getProfileId());
        v.put("merchandiseItemId", order.getMerchandiseItemId());
        v.put("itemTitle", order.getItemTitle());
        v.put("manufacturerName", order.getManufacturerName());
        v.put("selectedSize", order.getSelectedSize());
        v.put("selectedColor", order.getSelectedColor());
        v.put("quantity", order.getQuantity());
        v.put("totalPrice", order.getTotalPrice());
        v.put("orderDate", order.getOrderDate());
        v.put("shippingAddress", order.getShippingAddress());
        v.put("status", order.getStatus());
        return db.insert(TABLE_MERCH_ORDERS, null, v);
    }

    public List<MerchandiseOrder> getOrdersByProfile(long profileId) {
        List<MerchandiseOrder> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_MERCH_ORDERS, null, "profileId=?", new String[]{String.valueOf(profileId)}, null, null, "id DESC");
        if (c != null && c.moveToFirst()) {
            do {
                long id = c.getLong(c.getColumnIndexOrThrow("id"));
                long profId = c.getLong(c.getColumnIndexOrThrow("profileId"));
                long itemId = c.getLong(c.getColumnIndexOrThrow("merchandiseItemId"));
                String title = c.getString(c.getColumnIndexOrThrow("itemTitle"));
                String mfg = c.getString(c.getColumnIndexOrThrow("manufacturerName"));
                String size = c.getString(c.getColumnIndexOrThrow("selectedSize"));
                String color = c.getString(c.getColumnIndexOrThrow("selectedColor"));
                int qty = c.getInt(c.getColumnIndexOrThrow("quantity"));
                double price = c.getDouble(c.getColumnIndexOrThrow("totalPrice"));
                String date = c.getString(c.getColumnIndexOrThrow("orderDate"));
                String ship = c.getString(c.getColumnIndexOrThrow("shippingAddress"));
                String status = c.getString(c.getColumnIndexOrThrow("status"));
                list.add(new MerchandiseOrder(id, profId, itemId, title, mfg, size, color, qty, price, date, ship, status));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    // CHAT CRUD
    public long insertChatMessage(ChatMessage msg) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("projectId", msg.getProjectId());
        v.put("profileId", msg.getProfileId());
        v.put("senderName", msg.getSenderName());
        v.put("senderType", msg.getSenderType());
        v.put("text", msg.getText());
        v.put("timestamp", msg.getTimestamp());
        v.put("messageType", msg.getMessageType());
        v.put("approvalStatus", msg.getApprovalStatus());
        v.put("itemTitle", msg.getItemTitle());
        v.put("itemDetails", msg.getItemDetails());
        v.put("itemPrice", msg.getItemPrice());
        return db.insert(TABLE_CHAT, null, v);
    }

    public List<ChatMessage> getChatByProject(long projectId) {
        List<ChatMessage> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_CHAT, null, "projectId=?", new String[]{String.valueOf(projectId)}, null, null, "id ASC");
        if (c != null && c.moveToFirst()) {
            do {
                long id = c.getLong(c.getColumnIndexOrThrow("id"));
                long projId = c.getLong(c.getColumnIndexOrThrow("projectId"));
                long profId = c.getLong(c.getColumnIndexOrThrow("profileId"));
                String sName = c.getString(c.getColumnIndexOrThrow("senderName"));
                String sType = c.getString(c.getColumnIndexOrThrow("senderType"));
                String txt = c.getString(c.getColumnIndexOrThrow("text"));
                String time = c.getString(c.getColumnIndexOrThrow("timestamp"));
                String mType = c.getString(c.getColumnIndexOrThrow("messageType"));
                String status = c.getString(c.getColumnIndexOrThrow("approvalStatus"));
                String title = c.getString(c.getColumnIndexOrThrow("itemTitle"));
                String details = c.getString(c.getColumnIndexOrThrow("itemDetails"));
                double price = c.getDouble(c.getColumnIndexOrThrow("itemPrice"));
                list.add(new ChatMessage(id, projId, profId, sName, sType, txt, time, mType, status, title, details, price));
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public void updateChatApprovalStatus(long messageId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("approvalStatus", status);
        db.update(TABLE_CHAT, v, "id=?", new String[]{String.valueOf(messageId)});
    }

    // PAYMENT CRUD
    public long insertPayment(PaymentTransaction pay) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("profileId", pay.getProfileId());
        v.put("projectId", pay.getProjectId());
        v.put("invoiceId", pay.getInvoiceId());
        v.put("amount", pay.getAmount());
        v.put("paymentMethod", pay.getPaymentMethod());
        v.put("transactionDate", pay.getTransactionDate());
        v.put("status", pay.getStatus());
        v.put("referenceNumber", pay.getReferenceNumber());
        long payId = db.insert(TABLE_PAYMENTS, null, v);

        // Update Invoice Amount Paid
        Invoice inv = getInvoiceByProject(pay.getProjectId());
        if (inv != null) {
            inv.setAmountPaid(inv.getAmountPaid() + pay.getAmount());
            updateInvoice(inv);
        }
        return payId;
    }
}