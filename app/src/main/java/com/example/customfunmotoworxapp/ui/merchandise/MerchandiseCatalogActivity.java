package com.example.customfunmotoworxapp.ui.merchandise;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.MerchandiseItem;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;

import java.util.List;

public class MerchandiseCatalogActivity extends AppCompatActivity {

    private ProfileDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandise_catalog);

        dbHelper = new ProfileDatabaseHelper(this);
        RecyclerView rvMerch = findViewById(R.id.rv_merchandise);
        rvMerch.setLayoutManager(new LinearLayoutManager(this));

        List<MerchandiseItem> items = dbHelper.getAllMerchandise();
        MerchandiseAdapter adapter = new MerchandiseAdapter(items, item -> {
            Intent intent = new Intent(this, MerchandiseDetailActivity.class);
            intent.putExtra(MerchandiseDetailActivity.EXTRA_ITEM_ID, item.getId());
            startActivity(intent);
        });
        rvMerch.setAdapter(adapter);
    }
}