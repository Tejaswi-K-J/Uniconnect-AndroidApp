package com.example.uniconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import com.google.firebase.auth.FirebaseAuth;

public class StudentDashboard extends BaseActivity {

    LinearLayout cardViewEvents, cardProfile, cardLogout, cardViewAcademic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // UI elements
        cardViewEvents = findViewById(R.id.cardViewEvents);
        cardProfile = findViewById(R.id.cardProfile);
        cardLogout = findViewById(R.id.cardLogout);
        cardViewAcademic = findViewById(R.id.cardViewAcademic);


        // Open Club Events
        cardViewEvents.setOnClickListener(v ->
                startActivity(new Intent(this, EventListActivity.class)));

        // Open Profile
        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        // Open Academic Activities (lecturer posts)
        cardViewAcademic.setOnClickListener(v ->
                goTo(AcademicActivityListActivity.class));

        // Logout
        cardLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, OpeningInterfaceActivity.class));
            finish();
        });
    }
}
