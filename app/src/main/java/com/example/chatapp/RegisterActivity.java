package com.example.chatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    EditText etRegisterEmail, etRegisterPassword, etRegisterName;
    Button btnRegister, btnLoginPage;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();

        etRegisterEmail = findViewById(R.id.etRegisterEmail);
        etRegisterPassword = findViewById(R.id.etRegisterPassword);
        etRegisterName = findViewById(R.id.etRegisterName);
        btnRegister = findViewById(R.id.btnRegister);
        btnLoginPage = findViewById(R.id.btnLoginPage);


        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email =
                        etRegisterEmail.getText()
                                .toString()
                                .trim();

                String password =
                        etRegisterPassword.getText()
                                .toString()
                                .trim();

                String name =
                        etRegisterName.getText()
                                .toString()
                                .trim();

                if (email.isEmpty() || password.isEmpty()) {

                    Toast.makeText(
                            RegisterActivity.this,
                            "Enter Valid Email or Password",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    mAuth.createUserWithEmailAndPassword(
                            email,
                            password
                    ).addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {
                            mAuth.getCurrentUser().
                                    sendEmailVerification();
                            String uid =
                                    mAuth.getCurrentUser().getUid();


                            User user = new User(
                                    name,
                                    email,
                                    uid
                            );

                            FirebaseDatabase.getInstance()
                                            .getReference()
                                            .child("users")
                                            .child(uid)
                                        .setValue(user);


                            Toast.makeText(
                                    RegisterActivity.this,
                                    "Verification Email Sent Verify and Login",
                                    Toast.LENGTH_LONG
                            ).show();
                             Intent intent = new Intent(
                                     RegisterActivity.this,
                                     MainActivity.class
                             );
                             intent.putExtra("email", email);
                             startActivity(intent);
                             finish();

                        } else {

                            Toast.makeText(
                                    RegisterActivity.this,
                                    task.getException().getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }

                    });
                }
            }
        });

        btnLoginPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        RegisterActivity.this,
                        MainActivity.class
                );

                startActivity(intent);
            }
        });
    }
}