package com.example.chatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

import java.security.PrivateKey;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnRegisterPage;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegisterPage = findViewById(R.id.btnRegisterPage);

        mAuth = FirebaseAuth.getInstance();

        String emailFromRegister =
                getIntent().getStringExtra("email");

        if (emailFromRegister != null) {
            etEmail.setText(emailFromRegister);
        }

        btnRegisterPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        MainActivity.this,
                        RegisterActivity.class
                );

                startActivity(intent);
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = etEmail.getText()
                        .toString()
                        .trim();

                String password = etPassword.getText()
                        .toString()
                        .trim();

                if (email.isEmpty() || password.isEmpty()) {

                    Toast.makeText(
                            MainActivity.this,
                            "Enter Valid Email and Password",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    mAuth.signInWithEmailAndPassword(
                            email,
                            password
                    ).addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            if (mAuth.getCurrentUser() != null
                                    && mAuth.getCurrentUser().isEmailVerified()) {


                                Toast.makeText(
                                        MainActivity.this,
                                        "Login Successful",
                                        Toast.LENGTH_SHORT
                                ).show();

                                Intent intent = new Intent(
                                        MainActivity.this,
                                        HomeActivity.class
                                );

                                intent.putExtra("email", email);
                                startActivity(intent);
                                finish();

                            } else {

                                Toast.makeText(
                                        MainActivity.this,
                                        "Please verify your email first",
                                        Toast.LENGTH_LONG
                                ).show();

                                mAuth.signOut();
                            }

                        } else {

                            Toast.makeText(
                                    MainActivity.this,
                                    task.getException().getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }

                    });
                }
            }
        });
    }
}