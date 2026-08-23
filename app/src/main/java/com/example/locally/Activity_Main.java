package com.example.locally;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

public class Activity_Main extends AppCompatActivity {

    FirebaseAuth mAuth;
    BottomNavigationView bottomNav;
    MaterialToolbar toolbar;

    String userName = "";
    int currentTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);
        toolbar = findViewById(R.id.toolbar);

        mAuth = FirebaseAuth.getInstance();

        boolean openBookings = getIntent().getBooleanExtra("openBookings", false);


        if (openBookings) {
            loadFragment(new BookingFragment(), true);
            bottomNav.setSelectedItemId(R.id.bookings);
            updateToolbarTitle("bookings");
            currentTab = 1;
        } else {
            loadFragment(new HomeFragment(), true);
            updateToolbarTitle("home");
            currentTab = 0;
        }


        bottomNav.setOnItemSelectedListener(item -> {

            Fragment selectedFragment = null;
            int newTab = 0;

            if (item.getItemId() == R.id.home) {
                selectedFragment = new HomeFragment();
                updateToolbarTitle("home");
                newTab = 0;

            } else if (item.getItemId() == R.id.bookings) {
                selectedFragment = new BookingFragment();
                updateToolbarTitle("bookings");
                newTab = 1;

            } else if (item.getItemId() == R.id.profile) {
                selectedFragment = new ProfileFragment();
                updateToolbarTitle("profile");
                newTab = 2;

            } else if (item.getItemId() == R.id.about) {
                selectedFragment = new AboutFragment();
                updateToolbarTitle("about");
                newTab = 3;
            }

            if (selectedFragment != null) {
                boolean isForward = newTab > currentTab;
                loadFragment(selectedFragment, isForward);
                currentTab = newTab;
            }

            return true;
        });
    }


    String getGreeting() {
        int hour = java.util.Calendar.getInstance()
                .get(java.util.Calendar.HOUR_OF_DAY);

        if (hour < 12) return "Good Morning ";
        else if (hour < 17) return "Good Afternoon ";
        else return "Good Evening ";
    }

    void updateToolbarTitle(String tab) {

        FirebaseUser user = mAuth.getCurrentUser();

        if (tab.equals("home")) {

            if (user != null) {


                if (!userName.isEmpty()) {
                    toolbar.setTitle(getGreeting() + ", " + userName);
                    toolbar.setSubtitle("📍 Bhubaneswar ~ Find Trusted Local Services");
                    return;
                }

                String uid = user.getUid();

                FirebaseDatabase.getInstance()
                        .getReference("users")
                        .child(uid)
                        .get()
                        .addOnSuccessListener(snapshot -> {

                            if (snapshot.exists()) {
                                userName = snapshot.child("name").getValue(String.class);
                            }

                            if (userName == null || userName.isEmpty()) {
                                userName = "User";
                            }

                            toolbar.setTitle(getGreeting() + ", " + userName);
                            toolbar.setSubtitle("📍 Bhubaneswar");
                        });

            } else {
                toolbar.setTitle("Welcome Guest");
                toolbar.setSubtitle(null);
            }

        } else if (tab.equals("bookings")) {

            toolbar.setTitle("My Bookings");
            toolbar.setSubtitle(null);

        } else if (tab.equals("profile")) {

            toolbar.setTitle("My Profile");
            toolbar.setSubtitle(null);

        } else if (tab.equals("about")) {

            toolbar.setTitle("About");
            toolbar.setSubtitle(null);
        }
    }


    void loadFragment(Fragment fragment, boolean isForward) {

        if (isForward) {
            getSupportFragmentManager().beginTransaction()
                    .setCustomAnimations(
                            R.anim.slide_in_right,
                            R.anim.slide_out_left
                    )
                    .replace(R.id.frameLayout, fragment)
                    .commit();
        } else {
            getSupportFragmentManager().beginTransaction()
                    .setCustomAnimations(
                            R.anim.slide_in_left,
                            R.anim.slide_out_right
                    )
                    .replace(R.id.frameLayout, fragment)
                    .commit();
        }
    }
}