// MainActivity10.java
package com.example.voice;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainActivity10 extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DataAdapter adapter;
    private List<Project> projectList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main10);

        FirebaseApp.initializeApp(this); // Initialize Firebase

        recyclerView = findViewById(R.id.recyclerView1);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        projectList = new ArrayList<>();
        adapter = new DataAdapter(projectList);
        recyclerView.setAdapter(adapter);

        fetchDataFromFirebase();
    }

    private void fetchDataFromFirebase() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("government_projects");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                projectList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Project project = dataSnapshot.getValue(Project.class);
                    if (project != null) {
                        // ✅ Save the Firebase key for deletion later
                        project.setKey(dataSnapshot.getKey());
                        projectList.add(project);
                    }
                }
                adapter.updateData(projectList);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // You can log or toast the error here
            }
        });
    }
}
