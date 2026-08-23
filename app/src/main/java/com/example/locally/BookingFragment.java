package com.example.locally;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.Button;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookingFragment extends Fragment {

    RecyclerView recyclerView;
    BookingAdapter adapter;

    List<BookingModel> allBookings = new ArrayList<>();
    List<BookingModel> filteredBookings = new ArrayList<>();

    DatabaseReference ref;

    Button btnPending, btnCompleted;

    String currentFilter = "Pending";

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_booking, container, false);

        recyclerView = view.findViewById(R.id.recyclerBookings);
        btnPending = view.findViewById(R.id.btnPending);
        btnCompleted = view.findViewById(R.id.btnCompleted);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new BookingAdapter(getContext(), filteredBookings);
        recyclerView.setAdapter(adapter);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (user == null) {
            Toast.makeText(getContext(), "Please login to see bookings", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(getActivity(), Activity_Login.class));
            return view;
        }

        String currentUser = user.getEmail();

        ref = FirebaseDatabase.getInstance().getReference("bookings");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                allBookings.clear();

                for (DataSnapshot data : snapshot.getChildren()) {
                    BookingModel booking = data.getValue(BookingModel.class);

                    if (booking != null) {
                        booking.setId(data.getKey());

                        if (booking.getUserEmail().equals(currentUser)) {
                            allBookings.add(booking);
                        }
                    }
                }

                Collections.reverse(allBookings);
                filterBookings(currentFilter);
            }

            @Override
            public void onCancelled(DatabaseError error) {
            }
        });

        btnPending.setOnClickListener(v -> {
            currentFilter = "Pending";
            filterBookings("Pending");
        });

        btnCompleted.setOnClickListener(v -> {
            currentFilter = "Completed";
            filterBookings("Completed");
        });

        return view;
    }

    private void filterBookings(String status) {
        filteredBookings.clear();

        for (BookingModel booking : allBookings) {
            if (booking.getStatus().equals(status)) {
                filteredBookings.add(booking);
            }
        }

        adapter.notifyDataSetChanged();
    }
}