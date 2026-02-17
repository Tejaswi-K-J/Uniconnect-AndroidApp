package com.example.uniconnect;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.HashMap;
import java.util.Map;

public class AddAcademicActivityActivity extends BaseActivity {

    private static final int PICK_FILE = 101;

    EditText etTitle, etDescription, etSubject;
    Button btnUpload, btnPost;
    TextView tvAttachmentName;

    Uri fileUri = null;
    FirebaseFirestore db;
    StorageReference storageRef;

    ProgressDialog loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_academic_activity);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etSubject = findViewById(R.id.etSubject);
        btnUpload = findViewById(R.id.btnUploadAttachment);
        btnPost = findViewById(R.id.btnPost);
        tvAttachmentName = findViewById(R.id.tvAttachmentName);

        db = FirebaseFirestore.getInstance();
        storageRef = FirebaseStorage.getInstance().getReference("academic_attachments");

        loading = new ProgressDialog(this);
        loading.setCancelable(false);

        btnUpload.setOnClickListener(v -> selectAttachment());
        btnPost.setOnClickListener(v -> validateAndPost());
    }

    private void selectAttachment() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        startActivityForResult(intent, PICK_FILE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE && resultCode == RESULT_OK && data != null) {
            fileUri = data.getData();
            tvAttachmentName.setText(fileUri.getLastPathSegment());
        }
    }

    private void validateAndPost() {
        String title = etTitle.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Enter title", Toast.LENGTH_SHORT).show();
            return;
        }
        if (subject.isEmpty()) {
            Toast.makeText(this, "Enter subject", Toast.LENGTH_SHORT).show();
            return;
        }

        if (fileUri != null) {
            uploadFile(title, desc, subject);
        } else {
            saveToFirestore(title, desc, subject, null);
        }
    }

    private void uploadFile(String title, String desc, String subject) {
        loading.setMessage("Uploading attachment...");
        loading.show();

        StorageReference fileRef = storageRef.child(System.currentTimeMillis() + "_attachment");

        fileRef.putFile(fileUri)
                .addOnSuccessListener(taskSnapshot ->
                        fileRef.getDownloadUrl()
                                .addOnSuccessListener(uri ->
                                        saveToFirestore(title, desc, subject, uri.toString())
                                ))
                .addOnFailureListener(e -> {
                    loading.dismiss();
                    Toast.makeText(this, "Upload failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void saveToFirestore(String title, String desc, String subject, String fileUrl) {

        loading.setMessage("Posting academic activity...");
        loading.show();

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        db.collection("users").document(uid).get()
                .addOnSuccessListener(doc -> {

                    String lecturerName = doc.getString("name");
                    if (lecturerName == null) lecturerName = "Unknown Lecturer";

                    Map<String, Object> map = new HashMap<>();
                    map.put("title", title);
                    map.put("description", desc);
                    map.put("subject", subject);
                    map.put("attachment", fileUrl);
                    map.put("createdBy", uid);
                    map.put("createdByName", lecturerName);
                    map.put("createdAt", System.currentTimeMillis());

                    db.collection("academics")
                            .add(map)
                            .addOnSuccessListener(ref -> {
                                loading.dismiss();
                                Toast.makeText(this, "Academic activity posted", Toast.LENGTH_SHORT).show();
                                finish();
                            })
                            .addOnFailureListener(e -> {
                                loading.dismiss();
                                Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            });

                });
    }
}
