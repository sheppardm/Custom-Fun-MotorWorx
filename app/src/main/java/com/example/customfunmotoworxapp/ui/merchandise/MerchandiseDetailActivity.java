package com.example.customfunmotoworxapp.ui.merchandise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.MerchandiseItem;
import com.example.customfunmotoworxapp.data.MerchandiseOrder;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MerchandiseDetailActivity extends AppCompatActivity {

    public static final String EXTRA_ITEM_ID = "extra_item_id";

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private MerchandiseItem item;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandise_detail);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);

        long itemId = getIntent().getLongExtra(EXTRA_ITEM_ID, 1);
        List<MerchandiseItem> all = dbHelper.getAllMerchandise();
        for (MerchandiseItem m : all) {
            if (m.getId() == itemId) {
                item = m;
                break;
            }
        }
        if (item == null && !all.isEmpty()) {
            item = all.get(0);
        }

        TextView tvMfg = findViewById(R.id.tv_detail_mfg);
        TextView tvTitle = findViewById(R.id.tv_detail_merch_title);
        TextView tvPrice = findViewById(R.id.tv_detail_merch_price);
        TextView tvDesc = findViewById(R.id.tv_detail_merch_desc);
        Spinner spinnerSize = findViewById(R.id.spinner_merch_size);

        Button btnBuyMfg = findViewById(R.id.btn_buy_direct_mfg);
        Button btnOrderProfile = findViewById(R.id.btn_order_profile);

        if (item != null) {
            tvMfg.setText(item.getManufacturerName() + " Direct");
            tvTitle.setText(item.getTitle());
            tvPrice.setText(String.format("$%.2f", item.getPrice()));
            tvDesc.setText(item.getDescription());

            String[] sizes = item.getSizesAvailable().split(", ");
            ArrayAdapter<String> sAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sizes);
            spinnerSize.setAdapter(sAdapter);

            btnBuyMfg.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(item.getManufacturerDirectUrl()));
                startActivity(intent);
            });

            btnOrderProfile.setOnClickListener(v -> {
                long userId = sessionManager.getActiveUserId();
                UserProfile user = dbHelper.getUserById(userId);
                String shipAddr = user != null ? user.getShippingAddress() : "Default Shipping Address";
                String selectedSize = (String) spinnerSize.getSelectedItem();
                String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

                MerchandiseOrder order = new MerchandiseOrder(0, userId, item.getId(), item.getTitle(),
                        item.getManufacturerName(), selectedSize, "Standard Color", 1, item.getPrice(),
                        today, shipAddr, "Confirmed");

                long orderId = dbHelper.insertMerchandiseOrder(order);
                if (orderId > 0) {
                    Toast.makeText(this, "Order placed successfully for " + user.getFirstName() + "!", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to place order.", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}