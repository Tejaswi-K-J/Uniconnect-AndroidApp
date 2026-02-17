package com.example.uniconnect;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends BaseActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Step 1: User Not Logged In → Go to Opening Interface
        if (mAuth.getCurrentUser() == null) {
            startActivity(new Intent(MainActivity.this, OpeningInterfaceActivity.class));
            finish();
            return;
        }

        // Step 2: User Already Logged In → Fetch Role & Redirect
        redirectUserBasedOnRole();
    }

    private void redirectUserBasedOnRole() {
        String uid = mAuth.getCurrentUser().getUid();

        db.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener(doc -> {
                    if (!doc.exists()) {
                        // If user document missing → log out & go to Opening page
                        mAuth.signOut();
                        startActivity(new Intent(MainActivity.this, OpeningInterfaceActivity.class));
                        finish();
                        return;
                    }

                    String role = doc.getString("role");

                    if ("Student".equalsIgnoreCase(role)) {
                        startActivity(new Intent(MainActivity.this, StudentDashboard.class));
                    }
                    else if ("Lecturer".equalsIgnoreCase(role)) {
                        startActivity(new Intent(MainActivity.this, LecturerDashboard.class));
                    }
                    else if ("Club".equalsIgnoreCase(role)) {
                        startActivity(new Intent(MainActivity.this, ClubDashboard.class));
                    }
                    else {
                        // Unexpected role → logout
                        mAuth.signOut();
                        startActivity(new Intent(MainActivity.this, OpeningInterfaceActivity.class));
                    }

                    finish();
                })
                .addOnFailureListener(e -> {
                    mAuth.signOut();
                    startActivity(new Intent(MainActivity.this, OpeningInterfaceActivity.class));
                    finish();
                });
    }
}
