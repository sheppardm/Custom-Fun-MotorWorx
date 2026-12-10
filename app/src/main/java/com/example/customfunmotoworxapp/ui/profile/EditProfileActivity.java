package com.example.customfunmotoworxapp.ui.profile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;

public class EditProfileActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private UserProfile currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        long userId = sessionManager.getActiveUserId();
        currentUser = dbHelper.getUserById(userId);

        if (currentUser == null) {
            Toast.makeText(this, "Profile not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        EditText etFname = findViewById(R.id.et_edit_first_name);
        EditText etLname = findViewById(R.id.et_edit_last_name);
        EditText etEmail = findViewById(R.id.et_edit_email);
        EditText etPhone = findViewById(R.id.et_edit_phone);
        EditText etHome = findViewById(R.id.et_edit_home_address);
        EditText etShip = findViewById(R.id.et_edit_shipping_address);
        Button btnUpdate = findViewById(R.id.btn_update_profile);

        etFname.setText(currentUser.getFirstName());
        etLname.setText(currentUser.getLastName());
        etEmail.setText(currentUser.getEmail());
        etPhone.setText(currentUser.getPhone());
        etHome.setText(currentUser.getHomeAddress());
        etShip.setText(currentUser.getShippingAddress());

        btnUpdate.setOnClickListener(v -> {
            currentUser.setFirstName(etFname.getText().toString().trim());
            currentUser.setLastName(etLname.getText().toString().trim());
            currentUser.setEmail(etEmail.getText().toString().trim());
            currentUser.setPhone(etPhone.getText().toString().trim());
            currentUser.setHomeAddress(etHome.getText().toString().trim());
            currentUser.setShippingAddress(etShip.getText().toString().trim());

            dbHelper.updateUser(currentUser);
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}