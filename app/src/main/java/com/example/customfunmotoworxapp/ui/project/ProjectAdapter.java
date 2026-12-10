package com.example.customfunmotoworxapp.ui.project;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.MotoProject;

import java.util.List;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ViewHolder> {

    public interface OnProjectClickListener {
        void onProjectClick(MotoProject project);
    }

    private final List<MotoProject> projects;
    private final OnProjectClickListener listener;

    public ProjectAdapter(List<MotoProject> projects, OnProjectClickListener listener) {
        this.projects = projects;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project_dashboard, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MotoProject p = projects.get(position);
        holder.tvTitle.setText(p.getTitle());
        holder.tvStatus.setText(p.getStatus());
        holder.tvVin.setText("VIN: " + (p.getVin() != null && !p.getVin().isEmpty() ? p.getVin() : "Custom Build") +
                (p.isVinActive() ? " (ACTIVE MFG LINK)" : ""));
        holder.tvCurrentColor.setText("Current: " + p.getCurrentColor().getFormattedDisplay());
        holder.tvCompletedColor.setText("Completed: " + p.getCompletedColor().getFormattedDisplay());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProjectClick(p);
            }
        });
    }

    @Override
    public int getItemCount() {
        return projects.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvStatus, tvVin, tvCurrentColor, tvCompletedColor;

        ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_proj_item_title);
            tvStatus = itemView.findViewById(R.id.tv_proj_item_status);
            tvVin = itemView.findViewById(R.id.tv_proj_item_vin);
            tvCurrentColor = itemView.findViewById(R.id.tv_proj_item_current_color);
            tvCompletedColor = itemView.findViewById(R.id.tv_proj_item_completed_color);
        }
    }
}