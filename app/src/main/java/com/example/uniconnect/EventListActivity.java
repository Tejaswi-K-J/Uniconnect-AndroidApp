package com.example.uniconnect;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.List;
import java.util.Map;

public class EventListActivity extends BaseActivity {

    private LinearLayout eventsContainer;
    private FirebaseFirestore db;
    private String currentUid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);

        eventsContainer = findViewById(R.id.eventsContainer);
        db = FirebaseFirestore.getInstance();
        currentUid = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getUid() : null;

        loadEvents();
    }

    private void loadEvents() {
        eventsContainer.removeAllViews();

        db.collection("events")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(query -> {
                    for (DocumentSnapshot doc : query.getDocuments()) {
                        addEventCard(doc.getId(), doc.getData());
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to load events: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void addEventCard(String eventId, Map<String, Object> data) {

        String title = data.getOrDefault("title", "Untitled").toString();
        String description = data.getOrDefault("description", "").toString();
        String clubName = data.getOrDefault("clubName", "Unknown Club").toString();
        List<String> registered = (List<String>) data.get("registered");

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.card_background);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 20);
        card.setLayoutParams(params);
        card.setPadding(20, 20, 20, 20);

        TextView tvTitle = new TextView(this);
        tvTitle.setText(title);
        tvTitle.setTextSize(18);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView tvDesc = new TextView(this);
        tvDesc.setText(description);
        tvDesc.setPadding(0, 8, 0, 8);

        TextView tvPostedBy = new TextView(this);
        tvPostedBy.setText("Posted by: " + clubName);
        tvPostedBy.setTextSize(12);
        tvPostedBy.setPadding(0, 0, 0, 12);

        Button btnRegister = new Button(this);
        btnRegister.setText("Register");

        if (registered != null && currentUid != null && registered.contains(currentUid)) {
            btnRegister.setText("You are registered");
            btnRegister.setEnabled(false);
        } else {
            btnRegister.setOnClickListener(v -> registerToEvent(eventId));
        }

        card.addView(tvTitle);
        card.addView(tvDesc);
        card.addView(tvPostedBy);

        LinearLayout action = new LinearLayout(this);
        action.setGravity(Gravity.END);
        action.addView(btnRegister);

        card.addView(action);

        eventsContainer.addView(card);
    }

    private void registerToEvent(String eventId) {
        if (currentUid == null) {
            Toast.makeText(this, "Login to register", Toast.LENGTH_SHORT).show();
            return;
        }

        db.collection("events").document(eventId)
                .update("registered", FieldValue.arrayUnion(currentUid))
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Registered successfully", Toast.LENGTH_SHORT).show();
                    loadEvents();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
