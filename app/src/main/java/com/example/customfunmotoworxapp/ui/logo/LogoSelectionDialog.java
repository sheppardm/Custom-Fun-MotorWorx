package com.example.customfunmotoworxapp.ui.logo;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.example.customfunmotoworxapp.R;

public class LogoSelectionDialog {

    public interface OnLogoSelectedListener {
        void onLogoSelected(int logoOption);
    }

    public static void show(Context context, int currentOption, OnLogoSelectedListener listener) {
        Dialog dialog = new Dialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_logo_selection, null);
        dialog.setContentView(view);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        RadioGroup rgLogos = view.findViewById(R.id.rg_logo_options);
        RadioButton rb1 = view.findViewById(R.id.rb_logo_1);
        RadioButton rb2 = view.findViewById(R.id.rb_logo_2);
        RadioButton rb3 = view.findViewById(R.id.rb_logo_3);
        RadioButton rb4 = view.findViewById(R.id.rb_logo_4);
        RadioButton rb5 = view.findViewById(R.id.rb_logo_5);
        Button btnApply = view.findViewById(R.id.btn_apply_logo);

        switch (currentOption) {
            case 2: rb2.setChecked(true); break;
            case 3: rb3.setChecked(true); break;
            case 4: rb4.setChecked(true); break;
            case 5: rb5.setChecked(true); break;
            default: rb1.setChecked(true); break;
        }

        btnApply.setOnClickListener(v -> {
            int checkedId = rgLogos.getCheckedRadioButtonId();
            int selectedOption = 1;
            if (checkedId == R.id.rb_logo_2) selectedOption = 2;
            else if (checkedId == R.id.rb_logo_3) selectedOption = 3;
            else if (checkedId == R.id.rb_logo_4) selectedOption = 4;
            else if (checkedId == R.id.rb_logo_5) selectedOption = 5;

            if (listener != null) {
                listener.onLogoSelected(selectedOption);
            }
            dialog.dismiss();
        });

        dialog.show();
    }

    public static int getLogoDrawableRes(int option) {
        switch (option) {
            case 2: return R.drawable.ic_logo_option_2_badge;
            case 3: return R.drawable.ic_logo_option_3_tachometer;
            case 4: return R.drawable.ic_logo_option_4_chromoly_gear;
            case 5: return R.drawable.ic_logo_option_5_helmet_spark;
            default: return R.drawable.ic_logo_option_1_piston;
        }
    }
}