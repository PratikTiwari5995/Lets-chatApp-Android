package com.example.chatapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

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

        String receiverUid =
                getIntent().getStringExtra("uid");

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            finish();
            return;
        }

        String senderUid =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();

        String senderRoom =
                senderUid + receiverUid;

        String receiverRoom =
                receiverUid + senderUid;

        tvChatTitle.setText(userName);

        messages = new ArrayList<>();

        adapter = new MessageAdapter(messages);

        recyclerMessages.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerMessages.setAdapter(adapter);

        FirebaseDatabase.getInstance()
                .getReference()
                .child("chats")
                .child(senderRoom)
                .addValueEventListener(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    DataSnapshot snapshot) {

                                messages.clear();

                                for (DataSnapshot data :
                                        snapshot.getChildren()) {

                                    Message message =
                                            data.getValue(
                                                    Message.class
                                            );

                                    if (message != null) {
                                        messages.add(message);
                                    }
                                }

                                adapter.notifyDataSetChanged();

                                if (messages.size() > 0) {
                                    recyclerMessages.scrollToPosition(
                                            messages.size() - 1
                                    );
                                }
                            }

                            @Override
                            public void onCancelled(
                                    DatabaseError error) {

                            }
                        });

        btnSend.setOnClickListener(v -> {

            String text =
                    etMessage.getText()
                            .toString()
                            .trim();

            if (text.isEmpty()) {
                return;
            }

            Message message =
                    new Message(
                            text,
                            senderUid,
                            System.currentTimeMillis()
                    );

            FirebaseDatabase.getInstance()
                    .getReference()
                    .child("chats")
                    .child(senderRoom)
                    .push()
                    .setValue(message)
                    .addOnSuccessListener(unused -> {

                        FirebaseDatabase.getInstance()
                                .getReference()
                                .child("chats")
                                .child(receiverRoom)
                                .push()
                                .setValue(message);

                        Toast.makeText(
                                ChatActivity.this,
                                "Message Sent",
                                Toast.LENGTH_SHORT
                        ).show();

                        etMessage.setText("");
                    });
        });
    }
}