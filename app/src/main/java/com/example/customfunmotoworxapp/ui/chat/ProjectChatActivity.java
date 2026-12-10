package com.example.customfunmotoworxapp.ui.chat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ChatMessage;
import com.example.customfunmotoworxapp.data.MotoProject;
import com.example.customfunmotoworxapp.data.PaymentTransaction;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;
import com.example.customfunmotoworxapp.data.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProjectChatActivity extends AppCompatActivity {

    public static final String EXTRA_PROJECT_ID = "extra_project_id";

    private ProfileDatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private long projectId;

    private RecyclerView rvChat;
    private EditText etInput;
    private ChatMessageAdapter adapter;
    private List<ChatMessage> chatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_chat);

        dbHelper = new ProfileDatabaseHelper(this);
        sessionManager = new SessionManager(this);
        projectId = getIntent().getLongExtra(EXTRA_PROJECT_ID, 1);

        MotoProject proj = dbHelper.getProjectById(projectId);
        TextView tvHeader = findViewById(R.id.tv_chat_project_header);
        if (proj != null) {
            tvHeader.setText(proj.getTitle() + " Specialist Chat");
        }

        rvChat = findViewById(R.id.rv_chat_messages);
        etInput = findViewById(R.id.et_chat_input);
        Button btnSend = findViewById(R.id.btn_send_chat);
        Button btnSimulate = findViewById(R.id.btn_simulate_offer);

        rvChat.setLayoutManager(new LinearLayoutManager(this));

        loadChatMessages();

        btnSend.setOnClickListener(v -> sendMessage());

        btnSimulate.setOnClickListener(v -> simulateSpecialistOffer());
    }

    private void loadChatMessages() {
        chatList = dbHelper.getChatByProject(projectId);
        adapter = new ChatMessageAdapter(this, chatList, msg -> {
            PaymentDialog.show(this, msg.getItemPrice(), (amount, method) -> {
                long userId = sessionManager.getActiveUserId();
                String ref = "TXN-" + System.currentTimeMillis();
                String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

                PaymentTransaction pay = new PaymentTransaction(0, userId, projectId, 1, amount, method, date, "SUCCESS", ref);
                dbHelper.insertPayment(pay);

                dbHelper.updateChatApprovalStatus(msg.getId(), "PAID");
                Toast.makeText(this, "Payment of $" + String.format(Locale.US, "%.2f", amount) + " successful! Receipt #" + ref, Toast.LENGTH_LONG).show();
                loadChatMessages();
            });
        });
        rvChat.setAdapter(adapter);
        if (!chatList.isEmpty()) {
            rvChat.scrollToPosition(chatList.size() - 1);
        }
    }

    private void sendMessage() {
        String text = etInput.getText().toString().trim();
        if (text.isEmpty()) return;

        long userId = sessionManager.getActiveUserId();
        String time = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());

        ChatMessage msg = new ChatMessage(0, projectId, userId, "Rider", "USER", text, time, "TEXT", "NONE", "", "", 0.0);
        dbHelper.insertChatMessage(msg);

        etInput.setText("");
        loadChatMessages();
    }

    private void simulateSpecialistOffer() {
        long userId = sessionManager.getActiveUserId();
        String time = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());

        ChatMessage msg = new ChatMessage(0, projectId, userId, "MotoWorx Specialist", "SPECIALIST",
                "Proposed Change: ProTaper EVO 1-1/8 Handlebar Conversion Kit", time, "APPROVAL_REQUEST",
                "PENDING", "ProTaper EVO Handlebar Kit", "Includes CNC Billet Clamps & Billet Throttle Tube.", 149.99);
        dbHelper.insertChatMessage(msg);

        loadChatMessages();
    }
}