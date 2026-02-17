package com.example.uniconnect;

import android.os.Bundle;
import android.widget.LinearLayout;

public class ClubDashboard extends BaseActivity {

    LinearLayout cardPostEvent, cardManageEvents, cardViewActivities, cardRegisteredStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_club_dashboard);

        cardPostEvent = findViewById(R.id.cardPostEvent);
        cardManageEvents = findViewById(R.id.cardManageEvents);
        cardViewActivities = findViewById(R.id.cardViewActivities);
        cardRegisteredStudents = findViewById(R.id.cardRegisteredStudents);

        cardPostEvent.setOnClickListener(v ->
                goTo(AddEventActivity.class));

        cardManageEvents.setOnClickListener(v ->
                goTo(ManageEventsActivity.class));

        cardViewActivities.setOnClickListener(v ->
                goTo(ViewEventsActivity.class));

        cardRegisteredStudents.setOnClickListener(v ->
                goTo(RegisteredStudentsActivity.class));
    }
}
