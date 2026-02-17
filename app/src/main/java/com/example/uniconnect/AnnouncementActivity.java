package com.example.uniconnect;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AnnouncementActivity extends BaseActivity {

    private EditText etTitle, etBody;
    private Button btnPost;
    private FirebaseFirestore db;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_announcement);

        etTitle = findViewById(R.id.etAnnouncementTitle);
        etBody = findViewById(R.id.etAnnouncementBody);
        btnPost = findViewById(R.id.btnPostAnnouncement);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getUid() : null;

        btnPost.setOnClickListener(v -> postAnnouncement());
    }

    private void postAnnouncement() {
        String title = etTitle.getText().toString().trim();
        String body = etBody.getText().toString().trim();

        if (title.isEmpty() || body.isEmpty()) {
            Toast.makeText(this, "Enter title and announcement", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> ann = new HashMap<>();
        ann.put("title", title);
        ann.put("body", body);
        ann.put("authorId", userId);
        ann.put("createdAt", System.currentTimeMillis());

        db.collection("announcements").add(ann)
                .addOnSuccessListener(doc -> {
                    Toast.makeText(this, "Announcement posted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
