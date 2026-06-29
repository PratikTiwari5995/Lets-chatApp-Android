package com.example.chatapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    ArrayList<Message> messages;

    private static final int RECEIVED = 0;
    private static final int SENT = 1;

    public MessageAdapter(ArrayList<Message> messages) {
        this.messages = messages;
    }

    @Override
    public int getItemViewType(int position) {

        String currentUid =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();

        if(messages.get(position)
                .getSenderId()
                .equals(currentUid)) {

            return SENT;
        }

        return RECEIVED;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view;

        if(viewType == SENT) {

            view = LayoutInflater.from(parent.getContext())
                    .inflate(
                            R.layout.item_message_sent,
                            parent,
                            false
                    );

        } else {

            view = LayoutInflater.from(parent.getContext())
                    .inflate(
                            R.layout.item_message_received,
                            parent,
                            false
                    );
        }

        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull MessageViewHolder holder,
            int position) {

        Message message = messages.get(position);

        holder.tvMessagePreview.setText(
                message.getText()
        );

        holder.tvMessageTime.setText(
                "Now"
        );
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    public static class MessageViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvMessagePreview;
        TextView tvMessageTime;

        public MessageViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvMessagePreview =
                    itemView.findViewById(
                            R.id.tvMessagePreview
                    );

            tvMessageTime =
                    itemView.findViewById(
                            R.id.tvMessageTime
                    );
        }
    }
}