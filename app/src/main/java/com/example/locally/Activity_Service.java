package com.example.locally;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Activity_Service extends AppCompatActivity {

    RecyclerView recyclerView;
    List<ProviderModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service);


        String serviceName = getIntent().getStringExtra("service");


        if (serviceName != null) {
            setTitle(serviceName);
        }


        recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        list = new ArrayList<>();

        if (serviceName.equals("Electrician")) {

            list.add(new ProviderModel("Ravi Electrician", "9876543210", "⭐ 4.5", "Jagamara", "150"));
            list.add(new ProviderModel("Suresh Electrician", "9876543211", "⭐ 4.0", "Gandamunda", "200"));

        } else if (serviceName.equals("Carpenter")) {

            list.add(new ProviderModel("Ramesh Carpenter", "9876543220", "⭐ 4.5", "Saty Nagar", "500"));
            list.add(new ProviderModel("Mahesh Carpenter", "9876543221", "⭐ 4.0", "Master Canteen", "500"));

        } else if (serviceName.equals("Plumber")) {

            list.add(new ProviderModel("Naresh Plumber", "9876543230", "⭐ 4.5", "Jagamara", "199"));
            list.add(new ProviderModel("Rajesh Plumber", "9876543231", "⭐ 4.0", "Dumduma", "200"));

        } else if (serviceName.equals("AC Repair")) {
            list.add(new ProviderModel("Suresh AC Repair", "9876543240", "⭐ 4.5", "Khandagiri", "299"));
            list.add(new ProviderModel("Ramesh AC Repair", "9876543241", "⭐ 4.0", "Baramunda", "499"));
        }
          else if (serviceName.equals("Painting")) {
            list.add(new ProviderModel("Dharmik Paint", "9876543240", "⭐ 4.5", "Jagamara", "199"));
            list.add(new ProviderModel("Radhika Paint", "9876543241", "⭐ 4.0", "Gandamunda", "199"));
        }
          else if (serviceName.equals("Pest Control")) {
            list.add(new ProviderModel("Musa Pest Services", "9876543240", "⭐ 4.5", "Pahal", "499"));
            list.add(new ProviderModel("Aarush Pest Control", "9876543241", "⭐ 4.0", "Jaydev Vihar", "599"));
        }

        ProviderAdapter adapter = new ProviderAdapter(this, list, serviceName);
        recyclerView.setAdapter(adapter);
    }
}