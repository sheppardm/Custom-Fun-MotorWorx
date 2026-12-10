package com.example.customfunmotoworxapp.ui.color;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.ColorOption;

public class ColorPickerDialog {

    public interface OnColorPickedListener {
        void onColorPicked(ColorOption colorOption);
    }

    public static void show(Context context, String title, OnColorPickedListener listener) {
        Dialog dialog = new Dialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_color_picker, null);
        dialog.setContentView(view);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        ColorWheelView colorWheel = view.findViewById(R.id.color_wheel_view);
        View previewSwatch = view.findViewById(R.id.view_preview_swatch);
        EditText etHex = view.findViewById(R.id.et_color_hex);
        Spinner spinnerMfg = view.findViewById(R.id.spinner_mfg_colors);
        RadioGroup rgFinishes = view.findViewById(R.id.rg_finishes);
        Button btnSelect = view.findViewById(R.id.btn_select_color);
        Button btnCancel = view.findViewById(R.id.btn_cancel_color);

        final String[] selectedName = {"Custom Color"};

        String[] mfgPresets = new String[]{
                "Custom Color (Color Wheel)",
                "Yamaha Icon Blue (#0022AA)",
                "KTM Electric Orange (#FF6B00)",
                "Honda Championship White (#F5F5F5)",
                "Kawasaki Lime Green (#33CC33)",
                "Harley Vivid Black (#121212)",
                "Ducati Corse Red (#CC0000)"
        };

        String[] mfgHexes = new String[]{
                "#FF6B00", "#0022AA", "#FF6B00", "#F5F5F5", "#33CC33", "#121212", "#CC0000"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_dropdown_item, mfgPresets);
        spinnerMfg.setAdapter(adapter);

        colorWheel.setOnColorSelectedListener((colorHex, hexString) -> {
            previewSwatch.setBackgroundColor(colorHex);
            etHex.setText(hexString);
        });

        spinnerMfg.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                if (position > 0) {
                    selectedName[0] = mfgPresets[position].split(" \\(")[0];
                    int col = Color.parseColor(mfgHexes[position]);
                    colorWheel.setSelectedColor(col);
                    previewSwatch.setBackgroundColor(col);
                    etHex.setText(mfgHexes[position]);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnSelect.setOnClickListener(v -> {
            String hex = etHex.getText().toString().trim();
            if (hex.isEmpty()) hex = "#FF6B00";

            int selectedFinishId = rgFinishes.getCheckedRadioButtonId();
            String finish = "GLOSS";
            if (selectedFinishId == R.id.rb_finish_matte) {
                finish = "MATTE";
            } else if (selectedFinishId == R.id.rb_finish_metallic) {
                finish = "METALLIC";
            } else if (selectedFinishId == R.id.rb_finish_chromoly) {
                finish = "CHROMOLY";
            }

            boolean isPreset = spinnerMfg.getSelectedItemPosition() > 0;
            ColorOption option = new ColorOption(selectedName[0], hex, finish, isPreset);
            if (listener != null) {
                listener.onColorPicked(option);
            }
            dialog.dismiss();
        });

        dialog.show();
    }
}