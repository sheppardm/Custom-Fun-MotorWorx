package com.example.customfunmotoworxapp.ui.chat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ChatMessage;
import com.example.customfunmotoworxapp.data.PartItem;
import com.example.customfunmotoworxapp.data.ProfileDatabaseHelper;

import java.util.List;
import java.util.Locale;

public class ChatMessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_USER = 1;
    private static final int TYPE_SPECIALIST = 2;
    private static final int TYPE_APPROVAL = 3;
    private static final int TYPE_PAYMENT = 4;

    public interface OnPaymentRequestedListener {
        void onPaymentRequest(ChatMessage message);
    }

    private final Context context;
    private final List<ChatMessage> messages;
    private final ProfileDatabaseHelper dbHelper;
    private final OnPaymentRequestedListener paymentListener;

    public ChatMessageAdapter(Context context, List<ChatMessage> messages, OnPaymentRequestedListener paymentListener) {
        this.context = context;
        this.messages = messages;
        this.dbHelper = new ProfileDatabaseHelper(context);
        this.paymentListener = paymentListener;
    }

    @Override
    public int getItemViewType(int position) {
        ChatMessage msg = messages.get(position);
        if ("APPROVAL_REQUEST".equals(msg.getMessageType())) {
            return TYPE_APPROVAL;
        } else if ("PAYMENT_REQUEST".equals(msg.getMessageType())) {
            return TYPE_PAYMENT;
        } else if ("USER".equals(msg.getSenderType())) {
            return TYPE_USER;
        } else {
            return TYPE_SPECIALIST;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_USER) {
            View v = inflater.inflate(R.layout.item_chat_user, parent, false);
            return new UserViewHolder(v);
        } else if (viewType == TYPE_APPROVAL) {
            View v = inflater.inflate(R.layout.item_chat_approval, parent, false);
            return new ApprovalViewHolder(v);
        } else if (viewType == TYPE_PAYMENT) {
            View v = inflater.inflate(R.layout.item_chat_payment, parent, false);
            return new PaymentViewHolder(v);
        } else {
            View v = inflater.inflate(R.layout.item_chat_specialist, parent, false);
            return new SpecialistViewHolder(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessage msg = messages.get(position);

        if (holder instanceof UserViewHolder) {
            UserViewHolder u = (UserViewHolder) holder;
            u.tvText.setText(msg.getText());
            u.tvTime.setText(msg.getTimestamp());
        } else if (holder instanceof SpecialistViewHolder) {
            SpecialistViewHolder s = (SpecialistViewHolder) holder;
            s.tvSender.setText(msg.getSenderName());
            s.tvText.setText(msg.getText());
            s.tvTime.setText(msg.getTimestamp());
        } else if (holder instanceof ApprovalViewHolder) {
            ApprovalViewHolder a = (ApprovalViewHolder) holder;
            a.tvTitle.setText(msg.getItemTitle());
            a.tvDetails.setText(msg.getItemDetails());
            a.tvPrice.setText(String.format(Locale.US, "Proposed Cost: +$%.2f", msg.getItemPrice()));
            a.tvStatus.setText("Status: " + msg.getApprovalStatus());

            if ("APPROVED".equals(msg.getApprovalStatus())) {
                a.layoutButtons.setVisibility(View.GONE);
                a.tvStatus.setText("Status: APPROVED (Added to Project)");
            } else if ("DECLINED".equals(msg.getApprovalStatus())) {
                a.layoutButtons.setVisibility(View.GONE);
                a.tvStatus.setText("Status: DECLINED");
            } else {
                a.layoutButtons.setVisibility(View.VISIBLE);
                a.btnApprove.setOnClickListener(v -> {
                    msg.setApprovalStatus("APPROVED");
                    dbHelper.updateChatApprovalStatus(msg.getId(), "APPROVED");

                    // Insert as project part
                    PartItem p = new PartItem(0, msg.getProjectId(), "CUSTOM-REQ-" + msg.getId(),
                            "MotoWorx Custom Option", msg.getItemTitle(), msg.getItemPrice(), 1,
                            "NEW", "OEM_MANUFACTURER", "1-Year Warranty");
                    dbHelper.insertPart(p);

                    Toast.makeText(context, "Change approved! Added to project invoice.", Toast.LENGTH_SHORT).show();
                    notifyItemChanged(holder.getAdapterPosition());
                });

                a.btnDecline.setOnClickListener(v -> {
                    msg.setApprovalStatus("DECLINED");
                    dbHelper.updateChatApprovalStatus(msg.getId(), "DECLINED");
                    notifyItemChanged(holder.getAdapterPosition());
                });
            }
        } else if (holder instanceof PaymentViewHolder) {
            PaymentViewHolder p = (PaymentViewHolder) holder;
            p.tvTitle.setText(msg.getItemTitle());
            p.tvAmount.setText(String.format(Locale.US, "Amount Due: $%.2f", msg.getItemPrice()));
            p.tvStatus.setText("Status: " + msg.getApprovalStatus());

            if ("PAID".equals(msg.getApprovalStatus())) {
                p.btnPay.setVisibility(View.GONE);
                p.tvStatus.setText("Status: PAID IN FULL ✓");
            } else {
                p.btnPay.setVisibility(View.VISIBLE);
                p.btnPay.setOnClickListener(v -> {
                    if (paymentListener != null) {
                        paymentListener.onPaymentRequest(msg);
                    }
                });
            }
        }
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvText, tvTime;
        UserViewHolder(View itemView) {
            super(itemView);
            tvText = itemView.findViewById(R.id.tv_chat_user_text);
            tvTime = itemView.findViewById(R.id.tv_chat_user_time);
        }
    }

    static class SpecialistViewHolder extends RecyclerView.ViewHolder {
        TextView tvSender, tvText, tvTime;
        SpecialistViewHolder(View itemView) {
            super(itemView);
            tvSender = itemView.findViewById(R.id.tv_chat_sender_name);
            tvText = itemView.findViewById(R.id.tv_chat_specialist_text);
            tvTime = itemView.findViewById(R.id.tv_chat_specialist_time);
        }
    }

    static class ApprovalViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDetails, tvPrice, tvStatus;
        LinearLayout layoutButtons;
        Button btnApprove, btnDecline;

        ApprovalViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_approval_title);
            tvDetails = itemView.findViewById(R.id.tv_approval_details);
            tvPrice = itemView.findViewById(R.id.tv_approval_price);
            tvStatus = itemView.findViewById(R.id.tv_approval_status_badge);
            layoutButtons = itemView.findViewById(R.id.layout_approval_buttons);
            btnApprove = itemView.findViewById(R.id.btn_approve_change);
            btnDecline = itemView.findViewById(R.id.btn_decline_change);
        }
    }

    static class PaymentViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAmount, tvStatus;
        Button btnPay;

        PaymentViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_payment_title);
            tvAmount = itemView.findViewById(R.id.tv_payment_amount);
            tvStatus = itemView.findViewById(R.id.tv_payment_status_badge);
            btnPay = itemView.findViewById(R.id.btn_pay_card);
        }
    }
}