package com.example.chatapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    TextView tvChatTitle;
    TextView btnSend;
    EditText etMessage;
    RecyclerView recyclerMessages;
    ArrayList<Message> messages;
    MessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        tvChatTitle = findViewById(R.id.tvChatTitle);
        recyclerMessages = findViewById(R.id.recyclerMessages);
        btnSend = findViewById(R.id.btnSend);
        etMessage = findViewById(R.id.etMessage);


        String userName =
                getIntent().getStringExtra("name");
        String uid =
                getIntent().getStringExtra("uid");

        tvChatTitle.setText(
                userName + " (" + uid + ")"
        );

        // Create ArrayList
        messages = new ArrayList<>();
        messages.add(
                new Message(
                        "Hello",
                        "5:30 PM",
                        false
                )
        );

        messages.add(
                new Message(
                        "Hi",
                        "5:31 PM",
                        false
                )
        );


        btnSend.setOnClickListener(v -> {

            String text =
                    etMessage.getText()
                            .toString()
                            .trim();

            if (text.isEmpty()) {
                return;
            }

            messages.add(
                    new Message(
                            text,
                            "Now",
                            true
                    )
            );

            adapter.notifyItemInserted(
                    messages.size() - 1
            );

            recyclerMessages.scrollToPosition(
                    messages.size() - 1
            );

            etMessage.setText("");
        });

        // Create Adapter
        adapter =
                new MessageAdapter(messages);

        // Attach RecyclerView
        recyclerMessages.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerMessages.setAdapter(adapter);
    }
}