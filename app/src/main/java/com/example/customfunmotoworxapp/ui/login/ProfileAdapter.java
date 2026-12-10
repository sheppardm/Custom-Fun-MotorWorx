package com.example.customfunmotoworxapp.ui.login;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.customfunmotoworxapp.R;
import com.example.customfunmotoworxapp.data.UserProfile;

import java.util.List;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ViewHolder> {

    public interface OnProfileClickListener {
        void onProfileClick(UserProfile profile);
    }

    private final List<UserProfile> profiles;
    private final OnProfileClickListener listener;

    public ProfileAdapter(List<UserProfile> profiles, OnProfileClickListener listener) {
        this.profiles = profiles;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_profile_select, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserProfile profile = profiles.get(position);
        holder.tvName.setText(profile.getDisplayName());

        String initial = "U";
        if (profile.getFirstName() != null && !profile.getFirstName().isEmpty()) {
            initial = profile.getFirstName().substring(0, 1).toUpperCase();
        } else if (profile.getUsername() != null && !profile.getUsername().isEmpty()) {
            initial = profile.getUsername().substring(0, 1).toUpperCase();
        }
        holder.tvAvatar.setText(initial);

        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        try {
            shape.setColor(Color.parseColor(profile.getAvatarColorHex()));
        } catch (Exception e) {
            shape.setColor(Color.parseColor("#FF6B00"));
        }
        holder.tvAvatar.setBackground(shape);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProfileClick(profile);
            }
        });
    }

    @Override
    public int getItemCount() {
        return profiles.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar;
        TextView tvName;

        ViewHolder(View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tv_avatar_circle);
            tvName = itemView.findViewById(R.id.tv_profile_name);
        }
    }
}