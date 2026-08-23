package com.example.locally;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class Activity_EditProfile extends AppCompatActivity {

    EditText name, phone, address;
    Spinner genderSpinner;
    Button saveBtn;

    String selectedGender = "Select";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        name = findViewById(R.id.name);
        phone = findViewById(R.id.phone);
        address = findViewById(R.id.address);
        genderSpinner = findViewById(R.id.genderSpinner);
        saveBtn = findViewById(R.id.saveBtn);

        String[] genders = {"Select", "Male", "Female", "Trans", "Others"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                genders
        );

        genderSpinner.setAdapter(adapter);

        genderSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedGender = genders[position];
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {

            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .get()
                    .addOnSuccessListener(snapshot -> {

                        if (snapshot.exists()) {

                            String oldName = snapshot.child("name").getValue(String.class);
                            String oldPhone = snapshot.child("phone").getValue(String.class);
                            String oldAddress = snapshot.child("address").getValue(String.class);
                            String oldGender = snapshot.child("gender").getValue(String.class);

                            name.setText(oldName);
                            phone.setText(oldPhone);
                            address.setText(oldAddress);

                            if (oldGender != null) {
                                int spinnerPosition = adapter.getPosition(oldGender);
                                genderSpinner.setSelection(spinnerPosition);
                            }
                        }
                    });
        }

        saveBtn.setOnClickListener(v -> {

            if (FirebaseAuth.getInstance().getCurrentUser() == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
                return;
            }

            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .child("name").setValue(name.getText().toString());

            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .child("phone").setValue(phone.getText().toString());

            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .child("gender").setValue(selectedGender);

            FirebaseDatabase.getInstance()
                    .getReference("users")
                    .child(uid)
                    .child("address").setValue(address.getText().toString());

            Toast.makeText(this, "Profile Updated Successfully ✅", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}