package com.example.customfunmotoworxapp.ui.parts;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.PartItem;

import java.util.List;
import java.util.Locale;

public class PartAdapter extends RecyclerView.Adapter<PartAdapter.ViewHolder> {

    public interface OnPartClickListener {
        void onPartClick(PartItem part);
    }

    private final List<PartItem> parts;
    private final OnPartClickListener listener;

    public PartAdapter(List<PartItem> parts) {
        this(parts, null);
    }

    public PartAdapter(List<PartItem> parts, OnPartClickListener listener) {
        this.parts = parts;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_part, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PartItem part = parts.get(position);
        holder.tvDesc.setText(part.getDescription());
        holder.tvPrice.setText(String.format(Locale.US, "$%.2f", part.getTotalPrice()));
        holder.tvVendorNum.setText("Vendor: " + part.getVendorName() + " | Part #: " + part.getPartNumber());
        holder.tvCondWarr.setText("Condition: " + part.getCondition() + " (" + part.getPartSource() + ") | " + part.getManufacturerWarranty());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPartClick(part);
            }
        });
    }

    @Override
    public int getItemCount() {
        return parts.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDesc, tvPrice, tvVendorNum, tvCondWarr;

        ViewHolder(View itemView) {
            super(itemView);
            tvDesc = itemView.findViewById(R.id.tv_part_desc);
            tvPrice = itemView.findViewById(R.id.tv_part_price);
            tvVendorNum = itemView.findViewById(R.id.tv_part_vendor_num);
            tvCondWarr = itemView.findViewById(R.id.tv_part_cond_warr);
        }
    }
}