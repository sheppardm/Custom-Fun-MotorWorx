package com.example.customfunmotoworxapp.ui.merchandise;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.MerchandiseItem;

import java.util.List;

public class MerchandiseAdapter extends RecyclerView.Adapter<MerchandiseAdapter.ViewHolder> {

    public interface OnMerchandiseClickListener {
        void onItemClick(MerchandiseItem item);
    }

    private final List<MerchandiseItem> items;
    private final OnMerchandiseClickListener listener;

    public MerchandiseAdapter(List<MerchandiseItem> items, OnMerchandiseClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_merchandise, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MerchandiseItem item = items.get(position);
        holder.tvMfg.setText(item.getManufacturerName());
        holder.tvTitle.setText(item.getTitle());
        holder.tvDesc.setText(item.getDescription());
        holder.tvPrice.setText(String.format("$%.2f", item.getPrice()));
        holder.tvSizes.setText("Sizes: " + item.getSizesAvailable() + " | Direct Manufacturer");

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMfg, tvTitle, tvDesc, tvPrice, tvSizes;

        ViewHolder(View itemView) {
            super(itemView);
            tvMfg = itemView.findViewById(R.id.tv_merch_mfg);
            tvTitle = itemView.findViewById(R.id.tv_merch_title);
            tvDesc = itemView.findViewById(R.id.tv_merch_desc);
            tvPrice = itemView.findViewById(R.id.tv_merch_price);
            tvSizes = itemView.findViewById(R.id.tv_merch_sizes);
        }
    }
}