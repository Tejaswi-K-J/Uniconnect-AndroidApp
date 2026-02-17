package com.example.uniconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;

import com.google.firebase.firestore.*;

public class AcademicActivityListActivity extends BaseActivity {

    LinearLayout container;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);  // REUSE SAME LAYOUT

        container = findViewById(R.id.eventsContainer);
        db = FirebaseFirestore.getInstance();

        loadActivities();
    }

    private void loadActivities() {
        container.removeAllViews();

        db.collection("academics")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(query -> {
                    for (DocumentSnapshot doc : query) {
                        addCard(doc);
                    }
                });
    }

    private void addCard(DocumentSnapshot doc) {

        String title = doc.getString("title");
        String desc = doc.getString("description");
        String subject = doc.getString("subject");
        String createdBy = doc.getString("createdByName");
        String attachment = doc.getString("attachment");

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

        TextView tvSubject = new TextView(this);
        tvSubject.setText("Subject: " + subject);

        TextView tvPosted = new TextView(this);
        tvPosted.setText("Posted by: " + createdBy);

        TextView tvDesc = new TextView(this);
        tvDesc.setText(desc);
        tvDesc.setPadding(0, 8, 0, 12);

        Button btnView = new Button(this);
        btnView.setText(attachment != null ? "View Attachment" : "No Attachment");
        btnView.setEnabled(attachment != null);

        if (attachment != null) {
            btnView.setOnClickListener(v -> {
                Intent open = new Intent(Intent.ACTION_VIEW, Uri.parse(attachment));
                startActivity(open);
            });
        }

        card.addView(tvTitle);
        card.addView(tvSubject);
        card.addView(tvPosted);
        card.addView(tvDesc);

        LinearLayout action = new LinearLayout(this);
        action.setGravity(Gravity.END);
        action.addView(btnView);

        card.addView(action);

        container.addView(card);
    }

}
