package com.example.uniconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import com.google.firebase.auth.FirebaseAuth;

public class LecturerDashboard extends BaseActivity {

    LinearLayout cardAnnouncements, cardViewEventsLecturer;
    LinearLayout cardPostAcademic, cardViewAcademic, cardLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecturer_dashboard);

        // Existing cards
        cardAnnouncements = findViewById(R.id.cardAnnouncements);
        cardViewEventsLecturer = findViewById(R.id.cardViewEventsLecturer);

        // NEW academic activity cards
        cardPostAcademic = findViewById(R.id.cardPostAcademic);
        cardViewAcademic = findViewById(R.id.cardViewAcademic);
        cardLogout = findViewById(R.id.cardLogout);

        // Existing functionality
        cardAnnouncements.setOnClickListener(v ->
                startActivity(new Intent(this, AnnouncementActivity.class)));

        cardViewEventsLecturer.setOnClickListener(v ->
                startActivity(new Intent(this, EventListActivity.class)));

        // NEW: Post Academic Activity
        cardPostAcademic.setOnClickListener(v ->
                goTo(AddAcademicActivityActivity.class));

        // NEW: View Academic Activity List
        cardViewAcademic.setOnClickListener(v ->
                goTo(AcademicActivityListActivity.class));

        cardLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, OpeningInterfaceActivity.class));
            finish();
        });
    }
}
