package com.example.locally;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class ProfileFragment extends Fragment {

    TextView userName, userEmail;
    Button loginBtn, logoutBtn, deleteBtn,editProfileBtn;

    FirebaseAuth mAuth;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        userName = view.findViewById(R.id.userName);
        userEmail = view.findViewById(R.id.userEmail);

        loginBtn = view.findViewById(R.id.loginBtn);
        logoutBtn = view.findViewById(R.id.logoutBtn);
        deleteBtn = view.findViewById(R.id.deleteBtn);
        editProfileBtn = view.findViewById(R.id.editProfileBtn);
        mAuth = FirebaseAuth.getInstance();

        if (mAuth.getCurrentUser() != null) {

            String email = mAuth.getCurrentUser().getEmail();
            userEmail.setText(email);

            String uid = mAuth.getCurrentUser().getUid();


            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .get()
                    .addOnSuccessListener(snapshot -> {

                        if (snapshot.exists()) {
                            String name = snapshot.child("name").getValue(String.class);
                            userName.setText(name != null ? name : "User");
                        } else {
                            userName.setText("User");
                        }
                    });

            loginBtn.setVisibility(View.GONE);
            logoutBtn.setVisibility(View.VISIBLE);
            deleteBtn.setVisibility(View.VISIBLE);
            editProfileBtn.setVisibility(View.VISIBLE);

        }else {

            userName.setText("Guest");
            userEmail.setText("Not Logged In");

            loginBtn.setVisibility(View.VISIBLE);
            logoutBtn.setVisibility(View.GONE);
            deleteBtn.setVisibility(View.GONE);
            editProfileBtn.setVisibility(View.GONE);
        }
        loginBtn.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), Activity_Login.class));
        });

        editProfileBtn.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), Activity_EditProfile.class));
        });
        logoutBtn.setOnClickListener(v -> {

            mAuth.signOut();

            Toast.makeText(getContext(), "Logged out", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(getActivity(), Activity_Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });


        deleteBtn.setOnClickListener(v -> {

            if (mAuth.getCurrentUser() != null) {

                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
                builder.setTitle("Re-enter Password");

                final EditText input = new EditText(getContext());
                input.setHint("Enter Password");
                builder.setView(input);

                builder.setPositiveButton("Confirm", (dialog, which) -> {

                    String password = input.getText().toString();
                    String email = mAuth.getCurrentUser().getEmail();

                    com.google.firebase.auth.AuthCredential credential =
                            com.google.firebase.auth.EmailAuthProvider
                                    .getCredential(email, password);

                    mAuth.getCurrentUser().reauthenticate(credential)
                            .addOnSuccessListener(unused -> {

                                mAuth.getCurrentUser().delete()
                                        .addOnSuccessListener(u -> {

                                            Toast.makeText(getContext(), "Account Deleted", Toast.LENGTH_SHORT).show();

                                            Intent intent = new Intent(getActivity(), Activity_Login.class);
                                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            startActivity(intent);

                                        });

                            })
                            .addOnFailureListener(e -> {
                                Toast.makeText(getContext(), "Wrong Password", Toast.LENGTH_SHORT).show();
                            });

                });

                builder.setNegativeButton("Cancel", null);
                builder.show();
            }
        });

        return view;
    }
}