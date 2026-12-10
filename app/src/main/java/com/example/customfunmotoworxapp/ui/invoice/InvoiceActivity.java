package com.example.customfunmotoworxapp.ui.invoice;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.Invoice;
import com.example.customfunmotoworxapp.data.MotoProject;
import com.example.customfunmotoworxapp.data.PartItem;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;
import com.example.customfunmotoworxapp.data.UserProfile;
import com.example.customfunmotoworxapp.ui.parts.PartAdapter;

import java.util.List;
import java.util.Locale;

public class InvoiceActivity extends AppCompatActivity {

    public static final String EXTRA_PROJECT_ID = "extra_project_id";

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private long projectId;
    private MotoProject project;
    private Invoice invoice;
    private UserProfile user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invoice);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);
        projectId = getIntent().getLongExtra(EXTRA_PROJECT_ID, 1);

        project = dbHelper.getProjectById(projectId);
        invoice = dbHelper.getInvoiceByProject(projectId);
        long userId = sessionManager.getActiveUserId();
        user = dbHelper.getUserById(userId);

        TextView tvProjTitle = findViewById(R.id.tv_inv_project_title);
        TextView tvUserEmail = findViewById(R.id.tv_inv_user_email);
        TextView tvPartsTotal = findViewById(R.id.tv_inv_parts_total);
        TextView tvLabor = findViewById(R.id.tv_inv_labor);
        TextView tvSupplies = findViewById(R.id.tv_inv_supplies);
        TextView tvProjectedTotal = findViewById(R.id.tv_inv_projected_total);
        TextView tvPaid = findViewById(R.id.tv_inv_paid);
        TextView tvBalance = findViewById(R.id.tv_inv_balance_due);
        TextView tvWarranty = findViewById(R.id.tv_inv_warranty_disclosure);
        Button btnEmail = findViewById(R.id.btn_email_progress_invoice);

        RecyclerView rvParts = findViewById(R.id.rv_invoice_parts);
        rvParts.setLayoutManager(new LinearLayoutManager(this));

        if (project != null) {
            tvProjTitle.setText(project.getTitle() + " - Progress Invoice");
            tvWarranty.setText("Includes " + project.getWorkmanshipWarranty() + " on all labor and installations.");
        }

        if (user != null) {
            tvUserEmail.setText("Billed To: " + user.getDisplayName() + " (" + user.getEmail() + ")");
        }

        if (invoice != null) {
            tvPartsTotal.setText(String.format(Locale.US, "Parts Total: $%.2f", invoice.getPartsTotal()));
            tvLabor.setText(String.format(Locale.US, "Labor (%.1f hrs @ $%.2f/hr): $%.2f", invoice.getLaborHours(), invoice.getLaborRate(), invoice.getLaborTotal()));
            tvSupplies.setText(String.format(Locale.US, "Shop Supplies Fee (%.0f%%): $%.2f", invoice.getShopSuppliesRate() * 100, invoice.getShopSuppliesTotal()));
            tvProjectedTotal.setText(String.format(Locale.US, "PROJECTED TOTAL COST: $%.2f", invoice.getProjectedTotalCost()));
            tvPaid.setText(String.format(Locale.US, "Amount Paid to Date: $%.2f", invoice.getAmountPaid()));
            tvBalance.setText(String.format(Locale.US, "REMAINING BALANCE DUE: $%.2f", invoice.getBalanceDue()));
        }

        List<PartItem> parts = dbHelper.getPartsByProject(projectId);
        rvParts.setAdapter(new PartAdapter(parts));

        btnEmail.setOnClickListener(v -> sendInvoiceEmail());
    }

    private void sendInvoiceEmail() {
        if (user == null || user.getEmail() == null || user.getEmail().isEmpty()) {
            Toast.makeText(this, "No valid user email found in profile!", Toast.LENGTH_SHORT).show();
            return;
        }

        String recipient = user.getEmail();
        String subject = "Custom Fun MotorWorx - Progress Invoice for " + (project != null ? project.getTitle() : "Project");

        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(user.getDisplayName()).append(",\n\n");
        body.append("Here is your current progress invoice update for your ").append(project != null ? project.getTitle() : "vehicle").append(":\n\n");

        if (invoice != null) {
            body.append("---------------------------------------\n");
            body.append("Parts Total: $").append(String.format(Locale.US, "%.2f", invoice.getPartsTotal())).append("\n");
            body.append("Labor Cost: $").append(String.format(Locale.US, "%.2f", invoice.getLaborTotal())).append("\n");
            body.append("Shop Supplies Fee: $").append(String.format(Locale.US, "%.2f", invoice.getShopSuppliesTotal())).append("\n");
            body.append("=======================================\n");
            body.append("PROJECTED TOTAL COST: $").append(String.format(Locale.US, "%.2f", invoice.getProjectedTotalCost())).append("\n");
            body.append("Amount Paid: $").append(String.format(Locale.US, "%.2f", invoice.getAmountPaid())).append("\n");
            body.append("REMAINING BALANCE DUE: $").append(String.format(Locale.US, "%.2f", invoice.getBalanceDue())).append("\n");
            body.append("---------------------------------------\n\n");
        }

        if (project != null) {
            body.append("Workmanship Warranty: ").append(project.getWorkmanshipWarranty()).append("\n\n");
        }

        body.append("Thank you for choosing Custom Fun MotorWorx!\n");

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{recipient});
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body.toString());

        try {
            startActivity(Intent.createChooser(intent, "Email Progress Invoice..."));
        } catch (Exception e) {
            Toast.makeText(this, "No email client app found.", Toast.LENGTH_SHORT).show();
        }
    }
}