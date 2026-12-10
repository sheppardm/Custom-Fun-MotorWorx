package com.example.customfunmotoworxapp.ui.parts;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.PartItem;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.VendorCatalogService;

import java.util.List;

public class VendorPartsActivity extends AppCompatActivity {

    public static final String EXTRA_PROJECT_ID = "extra_project_id";

    private ProfileDatabaseHelper dbHelper;
    private long projectId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_parts);

        dbHelper = new ProfileDatabaseHelper(this);
        projectId = getIntent().getLongExtra(EXTRA_PROJECT_ID, 1);

        RecyclerView rvCatalog = findViewById(R.id.rv_vendor_catalog);
        rvCatalog.setLayoutManager(new LinearLayoutManager(this));

        List<PartItem> catalog = VendorCatalogService.getSampleVendorCatalog();
        PartAdapter adapter = new PartAdapter(catalog, sample -> {
            PartItem newPart = new PartItem(0, projectId, sample.getPartNumber(), sample.getVendorName(),
                    sample.getDescription(), sample.getPrice(), 1, sample.getCondition(),
                    sample.getPartSource(), sample.getManufacturerWarranty());

            dbHelper.insertPart(newPart);
            Toast.makeText(this, sample.getDescription() + " added to project invoice!", Toast.LENGTH_SHORT).show();
            finish();
        });
        rvCatalog.setAdapter(adapter);
    }
}