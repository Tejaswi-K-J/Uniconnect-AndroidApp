package com.example.uniconnect;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class RegisteredStudentsActivity extends BaseActivity {

    RecyclerView recyclerView;
    RegisteredStudentsAdapter adapter;
    ArrayList<StudentModel> studentList = new ArrayList<>();
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registered_students);

        recyclerView = findViewById(R.id.recyclerStudents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RegisteredStudentsAdapter(studentList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        fetchRegisteredStudents();
    }

    private void fetchRegisteredStudents() {
        db.collection("users")
                .whereEqualTo("role", "student")
                .get()
                .addOnSuccessListener(query -> {
                    studentList.clear();

                    for (QueryDocumentSnapshot doc : query) {
                        StudentModel s = new StudentModel(
                                doc.getString("name"),
                                doc.getString("email"),
                                doc.getString("department")
                        );
                        studentList.add(s);
                    }

                    adapter.notifyDataSetChanged();
                });
    }
}
