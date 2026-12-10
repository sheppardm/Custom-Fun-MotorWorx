package com.example.customfunmotoworxapp.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.MainActivity;
import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;

import java.util.List;

public class LoginActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private RecyclerView rvProfiles;
    private EditText etUsername;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        rvProfiles = findViewById(R.id.rv_profiles);
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        Button btnLogin = findViewById(R.id.btn_login);
        Button btnCreate = findViewById(R.id.btn_create_profile);
        ImageView ivLogo = findViewById(R.id.iv_login_logo);

        rvProfiles.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        loadSavedProfiles();

        btnLogin.setOnClickListener(v -> performLogin());

        btnCreate.setOnClickListener(v -> {
            startActivity(new Intent(this, CreateProfileActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSavedProfiles();
    }

    private void loadSavedProfiles() {
        List<UserProfile> profiles = dbHelper.getAllUsers();
        ProfileAdapter adapter = new ProfileAdapter(profiles, profile -> {
            sessionManager.setActiveUserId(profile.getId());
            Toast.makeText(this, "Welcome back, " + profile.getDisplayName() + "!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
        rvProfiles.setAdapter(adapter);
    }

    private void performLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        UserProfile user = dbHelper.authenticateUser(username, password);
        if (user != null) {
            sessionManager.setActiveUserId(user.getId());
            Toast.makeText(this, "Welcome, " + user.getDisplayName() + "!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Invalid credentials. Try rider_pro / password123", Toast.LENGTH_LONG).show();
        }
    }
}