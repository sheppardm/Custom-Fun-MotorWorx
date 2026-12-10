package com.example.customfunmotoworxapp.ui.chat;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.example.customfunmotoworxapp.R;

import java.util.Locale;

public class PaymentDialog {

    public interface OnPaymentCompletedListener {
        void onPaymentCompleted(double amount, String method);
    }

    public static void show(Context context, double amount, OnPaymentCompletedListener listener) {
        Dialog dialog = new Dialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_payment, null);
        dialog.setContentView(view);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        TextView tvAmount = view.findViewById(R.id.tv_payment_dialog_amount);
        RadioGroup rgMethods = view.findViewById(R.id.rg_payment_methods);
        RadioButton rbCard = view.findViewById(R.id.rb_pay_card);
        Button btnPay = view.findViewById(R.id.btn_complete_payment);

        tvAmount.setText(String.format(Locale.US, "Payment Total: $%.2f", amount));
        btnPay.setText(String.format(Locale.US, "Complete $%.2f Payment", amount));

        btnPay.setOnClickListener(v -> {
            String method = rbCard.isChecked() ? "Credit Card (**** 4829)" : "Google Pay";
            if (listener != null) {
                listener.onPaymentCompleted(amount, method);
            }
            dialog.dismiss();
        });

        dialog.show();
    }
}