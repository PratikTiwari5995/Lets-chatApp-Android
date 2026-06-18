package com.example.chatapp;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    ArrayList<Message> messages;
    private static final int RECEIVED = 0;
    private static final int SENT = 1;
    public MessageAdapter(ArrayList<Message> messages) {
        this.messages = messages;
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
                message.getTime()
        );

    }

    @Override
    public int getItemCount() {
        return messages.size();

    }

    @Override
    public int getItemViewType(int position) {

        if(messages.get(position).getIsSent()) {
            return SENT;
        }

        return RECEIVED;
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