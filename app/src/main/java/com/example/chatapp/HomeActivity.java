package com.example.chatapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // RecyclerView Setup Starts Here

        RecyclerView recyclerUsers =
                findViewById(R.id.recyclerUsers);

        ArrayList<User> users =
                new ArrayList<>();

        users.add(new User("Pratik Tiwari", "iamPratik5995@gmail.com"));
        users.add(new User("Ananya Sharma", "ananya.sharma01@gmail.com"));
        users.add(new User("Rohit Verma", "rohit.verma22@gmail.com"));
        users.add(new User("Sneha Patel", "sneha.patel33@gmail.com"));
        users.add(new User("Amit Kumar", "amit.kumar44@gmail.com"));
        users.add(new User("Neha Singh", "neha.singh55@gmail.com"));
        users.add(new User("Vikas Gupta", "vikas.gupta66@gmail.com"));
        users.add(new User("Priya Mehta", "priya.mehta77@gmail.com"));
        users.add(new User("Saurabh Joshi", "saurabh.joshi88@gmail.com"));
        users.add(new User("Kiran Desai", "kiran.desai99@gmail.com"));
        users.add(new User("Manish Yadav", "manish.yadav11@gmail.com"));
        users.add(new User("Pooja Nair", "pooja.nair22@gmail.com"));
        users.add(new User("Arjun Reddy", "arjun.reddy33@gmail.com"));
        users.add(new User("Ritika Malhotra", "ritika.malhotra44@gmail.com"));
        users.add(new User("Deepak Chauhan", "deepak.chauhan55@gmail.com"));
        users.add(new User("Shalini Kapoor", "shalini.kapoor66@gmail.com"));
        users.add(new User("Nikhil Bansal", "nikhil.bansal77@gmail.com"));
        users.add(new User("Meera Iyer", "meera.iyer88@gmail.com"));
        users.add(new User("Rahul Das", "rahul.das99@gmail.com"));
        users.add(new User("Komal Jain", "komal.jain11@gmail.com"));
        users.add(new User("Aditya Roy", "aditya.roy22@gmail.com"));
        users.add(new User("Divya Saxena", "divya.saxena33@gmail.com"));
        users.add(new User("Kunal Agarwal", "kunal.agarwal44@gmail.com"));
        users.add(new User("Swati Mishra", "swati.mishra55@gmail.com"));
        users.add(new User("Harsh Vardhan", "harsh.vardhan66@gmail.com"));



        UserAdapter adapter =
                new UserAdapter(users);

        recyclerUsers.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerUsers.setAdapter(adapter);

        // RecyclerView Setup Ends Here
    }
}