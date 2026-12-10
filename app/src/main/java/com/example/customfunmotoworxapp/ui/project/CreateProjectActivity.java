package com.example.customfunmotoworxapp.ui.project;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ColorOption;
import com.example.customfunmotoworxapp.data.MotoProject;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.VinDecoderHelper;
import com.example.customfunmotoworxapp.ui.color.ColorPickerDialog;

public class CreateProjectActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;

    private ColorOption currentColor = new ColorOption("Factory Slate", "#2D3039", "MATTE", true);
    private ColorOption completedColor = new ColorOption("Custom Apex Orange", "#FF6B00", "GLOSS", false);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_project);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        EditText etYear = findViewById(R.id.et_proj_year);
        EditText etMake = findViewById(R.id.et_proj_make);
        EditText etModel = findViewById(R.id.et_proj_model);
        EditText etVin = findViewById(R.id.et_proj_vin);

        Button btnCurrentColor = findViewById(R.id.btn_pick_current_color);
        Button btnCompletedColor = findViewById(R.id.btn_pick_completed_color);
        Spinner spinnerWarranty = findViewById(R.id.spinner_warranty);
        Button btnSubmit = findViewById(R.id.btn_create_project_submit);

        String[] warrantyOptions = new String[]{
                "90-Day Shop Workmanship Guarantee",
                "1-Year Complete Labor & Workmanship Warranty",
                "2-Year Extended Workmanship Coverage",
                "Limited Lifetime Workmanship Guarantee"
        };
        ArrayAdapter<String> wAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, warrantyOptions);
        spinnerWarranty.setAdapter(wAdapter);

        btnCurrentColor.setOnClickListener(v -> {
            ColorPickerDialog.show(this, "Select Current Color", option -> {
                currentColor = option;
                btnCurrentColor.setText("Current: " + option.getFormattedDisplay());
            });
        });

        btnCompletedColor.setOnClickListener(v -> {
            ColorPickerDialog.show(this, "Select Completed Color", option -> {
                completedColor = option;
                btnCompletedColor.setText("Completed: " + option.getFormattedDisplay());
            });
        });

        btnSubmit.setOnClickListener(v -> {
            String yrStr = etYear.getText().toString().trim();
            String make = etMake.getText().toString().trim();
            String model = etModel.getText().toString().trim();
            String vin = etVin.getText().toString().trim();

            if (yrStr.isEmpty() || make.isEmpty() || model.isEmpty()) {
                Toast.makeText(this, "Year, Make, and Model are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            int year = 2023;
            try {
                year = Integer.parseInt(yrStr);
            } catch (Exception ignored) {}

            boolean isActive = VinDecoderHelper.isVinActive(vin);
            String mfgUrl = VinDecoderHelper.getManufacturerUrl(vin, make);
            String warranty = (String) spinnerWarranty.getSelectedItem();
            long profileId = sessionManager.getActiveUserId();

            MotoProject p = new MotoProject(0, profileId, year, make, model, vin, isActive, mfgUrl, currentColor, completedColor, "In Progress", warranty);
            long id = dbHelper.insertProject(p);

            if (id > 0) {
                Toast.makeText(this, "Project created successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to create project.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}