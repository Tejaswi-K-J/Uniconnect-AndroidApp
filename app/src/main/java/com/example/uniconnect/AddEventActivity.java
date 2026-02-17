package com.example.uniconnect;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddEventActivity extends BaseActivity {

    private EditText etTitle, etDesc, etLink;
    private Button btnCreate;
    private FirebaseFirestore db;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        etTitle = findViewById(R.id.etEventTitle);
        etDesc = findViewById(R.id.etEventDescription);
        etLink = findViewById(R.id.etEventLink);
        btnCreate = findViewById(R.id.btnCreateEvent);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getUid() : null;

        btnCreate.setOnClickListener(v -> createEvent());
    }

    private void createEvent() {
        String title = etTitle.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        String link = etLink.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Enter title", Toast.LENGTH_SHORT).show();
            return;
        }

        if (userId == null) {
            Toast.makeText(this, "Not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        // Fetch club name from users collection
        db.collection("users").document(userId).get()
                .addOnSuccessListener(doc -> {
                    String clubName = doc.contains("name") ?
                            doc.getString("name") : "Unknown Club";

                    saveEventToFirestore(title, desc, link, clubName);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to fetch club name", Toast.LENGTH_SHORT).show());
    }

    private void saveEventToFirestore(String title, String desc, String link, String clubName) {

        Map<String, Object> event = new HashMap<>();
        event.put("title", title);
        event.put("description", desc);
        event.put("link", link);
        event.put("clubId", userId);
        event.put("clubName", clubName);
        event.put("createdAt", System.currentTimeMillis());

        db.collection("events").add(event)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Event created", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
