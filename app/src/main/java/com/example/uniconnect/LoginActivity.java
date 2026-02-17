package com.example.uniconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginActivity extends BaseActivity {

    private EditText emailET, passwordET;
    private Button loginBtn, goToRegisterBtn;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected boolean shouldCheckLogin() {
        return false;  // Login screen must NOT check login
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        emailET = findViewById(R.id.emailLogin);
        passwordET = findViewById(R.id.passwordLogin);
        loginBtn = findViewById(R.id.btnLogin);
        goToRegisterBtn = findViewById(R.id.btnGoToRegister);

        loginBtn.setOnClickListener(v -> loginUser());
        goToRegisterBtn.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void loginUser() {
        String email = emailET.getText().toString().trim();
        String password = passwordET.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    String uid = mAuth.getCurrentUser().getUid();

                    db.collection("users").document(uid).get()
                            .addOnSuccessListener(this::saveAndRedirect)
                            .addOnFailureListener(e ->
                                    Toast.makeText(this, "Failed to fetch role", Toast.LENGTH_SHORT).show());
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Login Failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void saveAndRedirect(DocumentSnapshot doc) {
        if (!doc.exists()) {
            Toast.makeText(this, "User record missing", Toast.LENGTH_SHORT).show();
            return;
        }

        String role = doc.getString("role");
        if (role == null) role = "student";

        // Save login
        prefs.edit()
                .putString("userId", mAuth.getCurrentUser().getUid())
                .putString("userRole", role.toLowerCase())
                .apply();

        // Redirect to HOME
        goToClear(HomeActivity.class);
    }
}
