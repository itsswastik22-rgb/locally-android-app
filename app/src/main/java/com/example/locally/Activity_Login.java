package com.example.locally;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class Activity_Login extends AppCompatActivity {

    FirebaseAuth mAuth;
    EditText user, pass;
    Button btn1;
    TextView tv1, tv2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        user = findViewById(R.id.email);
        pass = findViewById(R.id.password);

        btn1 = findViewById(R.id.loginBtn);
        tv1 = findViewById(R.id.textView);
        tv2 = findViewById(R.id.forgotPassword);

        Animation shake = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);

        btn1.setOnClickListener(v -> {

            String emailText = user.getText().toString().trim();
            String passwordText = pass.getText().toString().trim();

            if (emailText.isEmpty()) {
                user.setError("Email required");
                user.startAnimation(shake);
                return;
            }

            if (passwordText.isEmpty()) {
                pass.setError("Password required");
                pass.startAnimation(shake);
                return;
            }

            btn1.animate()
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(100)
                    .withEndAction(() ->
                            btn1.animate().scaleX(1f).scaleY(1f).setDuration(100)
                    );

            mAuth.signInWithEmailAndPassword(emailText, passwordText)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(this, Activity_Main.class));
                            finish();

                        } else {
                            pass.setError("Invalid email or password");
                            pass.startAnimation(shake);
                        }
                    });
        });

        tv1.setOnClickListener(v -> {
            startActivity(new Intent(this, Activity_Register.class));
        });

        tv2.setOnClickListener(v -> {

            String emailText = user.getText().toString().trim();

            if (emailText.isEmpty()) {
                user.setError("Enter email first");
                user.startAnimation(shake);
                return;
            }

            mAuth.sendPasswordResetEmail(emailText)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Reset link sent to your email", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }
}