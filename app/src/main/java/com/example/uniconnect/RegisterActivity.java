package com.example.uniconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends BaseActivity {

    private EditText emailET, passwordET, nameET, departmentET;
    private RadioGroup roleGroup;
    private Button registerBtn, goToLoginBtn;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected boolean shouldCheckLogin() {
        return false; // Registration screen should not require login
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        nameET = findViewById(R.id.nameRegister);
        departmentET = findViewById(R.id.departmentRegister);
        emailET = findViewById(R.id.emailRegister);
        passwordET = findViewById(R.id.passwordRegister);

        roleGroup = findViewById(R.id.roleGroup);
        registerBtn = findViewById(R.id.btnRegister);
        goToLoginBtn = findViewById(R.id.btnGoToLogin);

        registerBtn.setOnClickListener(v -> registerUser());
        goToLoginBtn.setOnClickListener(v ->
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class)));
    }

    private void registerUser() {
        String name = nameET.getText().toString().trim();
        String department = departmentET.getText().toString().trim();
        String email = emailET.getText().toString().trim();
        String password = passwordET.getText().toString().trim();

        int selectedRoleId = roleGroup.getCheckedRadioButtonId();
        if (selectedRoleId == -1) {
            Toast.makeText(this, "Select a role", Toast.LENGTH_SHORT).show();
            return;
        }

        if (name.isEmpty() || department.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        String role = ((RadioButton) findViewById(selectedRoleId)).getText().toString().toLowerCase();

        registerBtn.setEnabled(false);

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    String userId = mAuth.getCurrentUser().getUid();

                    Map<String, Object> userMap = new HashMap<>();
                    userMap.put("userId", userId);
                    userMap.put("name", name);
                    userMap.put("email", email);
                    userMap.put("department", department);
                    userMap.put("role", role);

                    db.collection("users").document(userId).set(userMap)
                            .addOnSuccessListener(aVoid -> {
                                Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                                finish();
                            })
                            .addOnFailureListener(e -> {
                                registerBtn.setEnabled(true);
                                Toast.makeText(this, "Failed to save user: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            });
                })
                .addOnFailureListener(e -> {
                    registerBtn.setEnabled(true);
                    Toast.makeText(this, "Registration Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
