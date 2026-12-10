package com.example.customfunmotoworxapp;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.data.MotoProject;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;
import com.example.customfunmotoworxapp.ui.login.LoginActivity;
import com.example.customfunmotoworxapp.ui.logo.LogoSelectionDialog;
import com.example.customfunmotoworxapp.ui.merchandise.MerchandiseCatalogActivity;
import com.example.customfunmotoworxapp.ui.profile.EditProfileActivity;
import com.example.customfunmotoworxapp.ui.project.CreateProjectActivity;
import com.example.customfunmotoworxapp.ui.project.ProjectAdapter;
import com.example.customfunmotoworxapp.ui.project.ProjectDetailActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private UserProfile currentUser;

    private ImageView ivDashLogo;
    private TextView tvAvatar, tvName, tvContact, tvAddress;
    private RecyclerView rvProjects;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        ivDashLogo = findViewById(R.id.iv_dash_logo);
        tvAvatar = findViewById(R.id.tv_user_avatar);
        tvName = findViewById(R.id.tv_user_name);
        tvContact = findViewById(R.id.tv_user_contact);
        tvAddress = findViewById(R.id.tv_user_address);
        rvProjects = findViewById(R.id.rv_dash_projects);

        Button btnSwitchLogo = findViewById(R.id.btn_switch_logo);
        Button btnEditProfile = findViewById(R.id.btn_edit_profile);
        Button btnSwitchUser = findViewById(R.id.btn_switch_user);
        Button btnNewProject = findViewById(R.id.btn_new_project);
        Button btnMerch = findViewById(R.id.btn_open_merch_store);

        rvProjects.setLayoutManager(new LinearLayoutManager(this));

        btnSwitchLogo.setOnClickListener(v -> showLogoDialog());

        btnEditProfile.setOnClickListener(v -> startActivity(new Intent(this, EditProfileActivity.class)));

        btnSwitchUser.setOnClickListener(v -> {
            sessionManager.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        btnNewProject.setOnClickListener(v -> startActivity(new Intent(this, CreateProjectActivity.class)));

        btnMerch.setOnClickListener(v -> startActivity(new Intent(this, MerchandiseCatalogActivity.class)));

        loadUserDataAndProjects();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        loadUserDataAndProjects();
    }

    private void loadUserDataAndProjects() {
        long userId = sessionManager.getActiveUserId();
        currentUser = dbHelper.getUserById(userId);

        if (currentUser == null) {
            sessionManager.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ivDashLogo.setImageResource(LogoSelectionDialog.getLogoDrawableRes(currentUser.getSelectedLogoOption()));

        tvName.setText(currentUser.getDisplayName());
        tvContact.setText((currentUser.getEmail() != null ? currentUser.getEmail() : "") +
                " | " + (currentUser.getPhone() != null ? currentUser.getPhone() : ""));
        tvAddress.setText("Ship: " + (currentUser.getShippingAddress() != null ? currentUser.getShippingAddress() : "N/A"));

        String initial = "U";
        if (currentUser.getFirstName() != null && !currentUser.getFirstName().isEmpty()) {
            initial = currentUser.getFirstName().substring(0, 1).toUpperCase();
        } else if (currentUser.getUsername() != null && !currentUser.getUsername().isEmpty()) {
            initial = currentUser.getUsername().substring(0, 1).toUpperCase();
        }
        tvAvatar.setText(initial);

        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        try {
            shape.setColor(Color.parseColor(currentUser.getAvatarColorHex()));
        } catch (Exception e) {
            shape.setColor(Color.parseColor("#FF6B00"));
        }
        tvAvatar.setBackground(shape);

        List<MotoProject> projects = dbHelper.getProjectsByProfile(userId);
        ProjectAdapter adapter = new ProjectAdapter(projects, proj -> {
            Intent intent = new Intent(this, ProjectDetailActivity.class);
            intent.putExtra(ProjectDetailActivity.EXTRA_PROJECT_ID, proj.getId());
            startActivity(intent);
        });
        rvProjects.setAdapter(adapter);
    }

    private void showLogoDialog() {
        if (currentUser == null) return;
        LogoSelectionDialog.show(this, currentUser.getSelectedLogoOption(), logoOption -> {
            currentUser.setSelectedLogoOption(logoOption);
            dbHelper.updateUser(currentUser);
            ivDashLogo.setImageResource(LogoSelectionDialog.getLogoDrawableRes(logoOption));
        });
    }
}