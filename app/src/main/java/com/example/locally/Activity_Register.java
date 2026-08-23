package com.example.locally;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Activity_Register extends AppCompatActivity {

    FirebaseAuth mAuth;
    EditText mail, pass, name;
    Button btn1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();

        mail = findViewById(R.id.email);
        pass = findViewById(R.id.password);
        name = findViewById(R.id.editTextText);

        btn1 = findViewById(R.id.registerBtn);

        Animation shake = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);

        pass.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String password = s.toString();

                if (!isValidPassword(password)) {
                    pass.setError("Weak password");
                } else {
                    pass.setError(null);
                }
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        btn1.setOnClickListener(v -> {

            String emailText = mail.getText().toString().trim();
            String passwordText = pass.getText().toString().trim();
            String nameText = name.getText().toString().trim();

            if (nameText.isEmpty()) {
                name.setError("Name required");
                name.startAnimation(shake);
                return;
            }

            if (emailText.isEmpty()) {
                mail.setError("Email required");
                mail.startAnimation(shake);
                return;
            }

            if (!isValidPassword(passwordText)) {
                pass.setError("Min 6 chars, 1 uppercase & 1 number");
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

            mAuth.createUserWithEmailAndPassword(emailText, passwordText)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

                            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users");
                            UserModel user = new UserModel(nameText, emailText);

                            ref.child(uid).setValue(user);

                            Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(this, Activity_Login.class));
                            finish();

                        } else {
                            Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 6 &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*\\d.*");
    }
}