package com.example.voice;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ApprovedPostsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PostAdapter1 adapter;
    private List<Post1> postList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_approved_posts);

        recyclerView = findViewById(R.id.recyclerViewApprovedPosts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        postList = new ArrayList<>();
        adapter = new PostAdapter1(this, postList);

        // adapter = new PostAdapter1(postList);
        recyclerView.setAdapter(adapter);

        loadApprovedPosts();
    }

    private void loadApprovedPosts() {
        DatabaseReference approvedRef = FirebaseDatabase.getInstance().getReference("ApprovedPosts");

        approvedRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                postList.clear(); // clear old data
                for (DataSnapshot postSnap : snapshot.getChildren()) {
                    Post1 post = postSnap.getValue(Post1.class);
                    if (post != null) {
                        postList.add(post); // add each approved post
                    }
                }
                adapter.notifyDataSetChanged(); // refresh RecyclerView
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ApprovedPostsActivity.this,
                        "Error loading posts: " + error.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
