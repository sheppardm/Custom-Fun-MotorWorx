package com.example.customfunmotoworxapp.ui.project;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.MotoProject;
import com.example.customfunmotoworxapp.data.PartItem;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.ui.chat.ProjectChatActivity;
import com.example.customfunmotoworxapp.ui.invoice.InvoiceActivity;
import com.example.customfunmotoworxapp.ui.parts.PartAdapter;
import com.example.customfunmotoworxapp.ui.parts.VendorPartsActivity;

import java.util.List;

public class ProjectDetailActivity extends AppCompatActivity {

    public static final String EXTRA_PROJECT_ID = "extra_project_id";

    private ProfileDatabaseHelper dbHelper;
    private long projectId;
    private MotoProject project;

    private TextView tvTitle, tvStatus, tvVin, tvCurrentColor, tvCompletedColor, tvWarranty;
    private Button btnMfgUrl, btnChat, btnParts, btnInvoice;
    private RecyclerView rvParts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_detail);

        dbHelper = new ProfileDatabaseHelper(this);
        projectId = getIntent().getLongExtra(EXTRA_PROJECT_ID, -1);

        tvTitle = findViewById(R.id.tv_detail_title);
        tvStatus = findViewById(R.id.tv_detail_status);
        tvVin = findViewById(R.id.tv_detail_vin);
        btnMfgUrl = findViewById(R.id.btn_open_mfg_url);
        tvCurrentColor = findViewById(R.id.tv_badge_current_color);
        tvCompletedColor = findViewById(R.id.tv_badge_completed_color);
        tvWarranty = findViewById(R.id.tv_detail_warranty);

        btnChat = findViewById(R.id.btn_open_chat);
        btnParts = findViewById(R.id.btn_open_parts);
        btnInvoice = findViewById(R.id.btn_open_invoice);
        rvParts = findViewById(R.id.rv_project_parts);

        rvParts.setLayoutManager(new LinearLayoutManager(this));

        loadProjectDetails();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProjectDetails();
    }

    private void loadProjectDetails() {
        project = dbHelper.getProjectById(projectId);
        if (project == null) {
            Toast.makeText(this, "Project not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvTitle.setText(project.getTitle());
        tvStatus.setText("Status: " + project.getStatus());
        tvVin.setText("VIN: " + (project.getVin() != null && !project.getVin().isEmpty() ? project.getVin() : "N/A") +
                (project.isVinActive() ? " (ACTIVE)" : " (CUSTOM BUILD)"));

        if (project.isVinActive() && project.getManufacturerUrl() != null) {
            btnMfgUrl.setVisibility(View.VISIBLE);
            btnMfgUrl.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(project.getManufacturerUrl()));
                startActivity(intent);
            });
        } else {
            btnMfgUrl.setVisibility(View.GONE);
        }

        tvCurrentColor.setText("Current: " + project.getCurrentColor().getFormattedDisplay());
        tvCompletedColor.setText("Completed: " + project.getCompletedColor().getFormattedDisplay());
        tvWarranty.setText("Workmanship Warranty: " + project.getWorkmanshipWarranty());

        btnChat.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProjectChatActivity.class);
            intent.putExtra(ProjectChatActivity.EXTRA_PROJECT_ID, projectId);
            startActivity(intent);
        });

        btnParts.setOnClickListener(v -> {
            Intent intent = new Intent(this, VendorPartsActivity.class);
            intent.putExtra(VendorPartsActivity.EXTRA_PROJECT_ID, projectId);
            startActivity(intent);
        });

        btnInvoice.setOnClickListener(v -> {
            Intent intent = new Intent(this, InvoiceActivity.class);
            intent.putExtra(InvoiceActivity.EXTRA_PROJECT_ID, projectId);
            startActivity(intent);
        });

        List<PartItem> parts = dbHelper.getPartsByProject(projectId);
        rvParts.setAdapter(new PartAdapter(parts));
    }
}