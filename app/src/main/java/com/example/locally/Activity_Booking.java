package com.example.locally;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;

public class Activity_Booking extends AppCompatActivity {

    TextView providerName, tvDateTime;
    EditText address;
    Button confirmBtn, btnDate, btnTime;

    String provider, service;

    int year, month, day, hour, minute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        providerName = findViewById(R.id.providerName);
        address = findViewById(R.id.address);
        confirmBtn = findViewById(R.id.confirmBtn);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);
        tvDateTime = findViewById(R.id.tvDateTime);

        provider = getIntent().getStringExtra("provider");
        service = getIntent().getStringExtra("service");

        providerName.setText(provider);

        Calendar calendar = Calendar.getInstance();


        btnDate.setOnClickListener(v -> {
            year = calendar.get(Calendar.YEAR);
            month = calendar.get(Calendar.MONTH);
            day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(this,
                    (view, y, m, d) -> {
                        year = y;
                        month = m;
                        day = d;
                        updateDateTime();
                    }, year, month, day);


            datePicker.getDatePicker().setMinDate(System.currentTimeMillis());

            datePicker.show();
        });


        btnTime.setOnClickListener(v -> {
            hour = calendar.get(Calendar.HOUR_OF_DAY);
            minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(this,
                    (view, h, m) -> {
                        hour = h;
                        minute = m;
                        updateDateTime();
                    }, hour, minute, true);

            timePicker.show();
        });


        confirmBtn.setOnClickListener(v -> {

            String userAddress = address.getText().toString().trim();
            String userDateTime = tvDateTime.getText().toString();

            if (userAddress.isEmpty() || userDateTime.equals("No date & time selected")) {
                Toast.makeText(this, "Select date, time & address", Toast.LENGTH_SHORT).show();
                return;
            }

            if (FirebaseAuth.getInstance().getCurrentUser() == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
                return;
            }

            String userEmail = FirebaseAuth.getInstance().getCurrentUser().getEmail();

            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("bookings");

            String id = ref.push().getKey();

            BookingModel booking = new BookingModel(
                    service,
                    provider,
                    userEmail,
                    userAddress,
                    userDateTime,
                    "Pending"
            );

            ref.child(id).setValue(booking)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Booked Successfully ✅", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(Activity_Booking.this, Activity_Main.class);
                        intent.putExtra("openBookings", true);
                        startActivity(intent);
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        });
    }

    private void updateDateTime() {
        String ampm = (hour >= 12) ? "PM" : "AM";
        int hourFormatted = (hour % 12 == 0) ? 12 : hour % 12;

        String dateTime = day + "/" + (month + 1) + "/" + year +
                " " + hourFormatted + ":" + String.format("%02d", minute) + " " + ampm;

        tvDateTime.setText(dateTime);
    }
}