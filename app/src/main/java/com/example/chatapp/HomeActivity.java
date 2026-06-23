package com.example.chatapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // RecyclerView Setup Starts Here
        ArrayList<User> users;
        UserAdapter adapter;

        users = new ArrayList<>();
        adapter = new UserAdapter(users);
        String currentUid =
                    FirebaseAuth.getInstance()
                            .getCurrentUser()
                            .getUid();


        RecyclerView recyclerUsers =
                findViewById(R.id.recyclerUsers);
        recyclerUsers.setLayoutManager(
                new LinearLayoutManager(this)
        );


        recyclerUsers.setAdapter(adapter);


        FirebaseDatabase.getInstance()
                .getReference()
                .child("users")
                .addValueEventListener(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    DataSnapshot snapshot) {

                                users.clear();

                                for(DataSnapshot data :
                                        snapshot.getChildren()) {

                                    User user =
                                            data.getValue(
                                                    User.class
                                            );
                                    if(user != null &&
                                            !user.getUid().equals(currentUid)) {

                                        users.add(user);
                                    }

                                }

                                adapter.notifyDataSetChanged();
                            }

                            @Override
                            public void onCancelled(
                                    DatabaseError error) {

                            }
                        });
        // RecyclerView Setup Ends Here
    }
}