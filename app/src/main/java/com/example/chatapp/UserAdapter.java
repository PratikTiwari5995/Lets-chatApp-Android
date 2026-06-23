package com.example.chatapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    ArrayList<User> users;

    public UserAdapter(ArrayList<User> users) {
        this.users = users;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        String name = users.get(position).getName();
        String email = users.get(position).getEmail();
        String uid = users.get(position).getUid();
        holder.tvUserName.setText(name);
        holder.tvUserEmail.setText(email);
        // Sets first letter of name as avatar (e.g "R" for Rahul)
        holder.tvUserAvatar.setText(
                String.valueOf(users.get(position).getName().charAt(0)).toUpperCase()
        );
        // Sting up the click Intent
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(
                    v.getContext(),
                    ChatActivity.class
            );
            intent.putExtra("name", name);
            intent.putExtra("uid", uid);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }



    public static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView tvUserName;
        TextView tvUserEmail;
        TextView tvUserAvatar;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);

            // Name: tvUserName
            tvUserName = itemView.findViewById(R.id.tvUserName);
            // Email ID: tvUserEmail
            tvUserEmail = itemView.findViewById(R.id.tvUserEmail);
            // Avatar initial TextView
            tvUserAvatar = itemView.findViewById(R.id.tvUserAvatar);

        }
    }
}