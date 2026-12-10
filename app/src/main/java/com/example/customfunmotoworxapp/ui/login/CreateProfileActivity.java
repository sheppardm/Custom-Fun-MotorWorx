package com.example.customfunmotoworxapp.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.customfunmotoworxapp.MainActivity;
import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;

public class CreateProfileActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private String selectedColorHex = "#FF6B00";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_profile);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        EditText etUsername = findViewById(R.id.et_create_username);
        EditText etPassword = findViewById(R.id.et_create_password);
        EditText etFirstName = findViewById(R.id.et_create_first_name);
        EditText etLastName = findViewById(R.id.et_create_last_name);
        EditText etEmail = findViewById(R.id.et_create_email);
        EditText etPhone = findViewById(R.id.et_create_phone);
        EditText etHome = findViewById(R.id.et_create_home_address);
        EditText etShip = findViewById(R.id.et_create_shipping_address);

        Button btnOrange = findViewById(R.id.btn_color_orange);
        Button btnBlue = findViewById(R.id.btn_color_blue);
        Button btnGreen = findViewById(R.id.btn_color_green);
        Button btnPurple = findViewById(R.id.btn_color_purple);
        Button btnSave = findViewById(R.id.btn_save_profile);

        btnOrange.setOnClickListener(v -> selectedColorHex = "#FF6B00");
        btnBlue.setOnClickListener(v -> selectedColorHex = "#2196F3");
        btnGreen.setOnClickListener(v -> selectedColorHex = "#4CAF50");
        btnPurple.setOnClickListener(v -> selectedColorHex = "#9C27B0");

        btnSave.setOnClickListener(v -> {
            String uname = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String fname = etFirstName.getText().toString().trim();
            String lname = etLastName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String home = etHome.getText().toString().trim();
            String ship = etShip.getText().toString().trim();

            if (uname.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Username and Password are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            UserProfile user = new UserProfile(0, uname, pass, fname, lname, email, phone, home, ship, selectedColorHex, 1);
            long id = dbHelper.insertUser(user);
            if (id > 0) {
                sessionManager.setActiveUserId(id);
                Toast.makeText(this, "Profile created successfully!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Username already exists. Choose another.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}