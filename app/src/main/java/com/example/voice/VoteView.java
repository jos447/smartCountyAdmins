package com.example.voice;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class VoteView extends AppCompatActivity {
    ArrayList<Vote> addClass;
    RecyclerView recyclerView;
    VoteAdapter addClassAdapter;
    DatabaseReference databaseReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vote_view);
        recyclerView=findViewById(R.id.recyclerView1);
        addClass=new ArrayList<>();
        addClassAdapter=new VoteAdapter(addClass);
        databaseReference= FirebaseDatabase.getInstance().getReference("Voting");
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(addClassAdapter);

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                addClass.clear();
                for (DataSnapshot snapshot1 : snapshot.getChildren()) {
                   Vote addClass1 = snapshot1.getValue(Vote.class);
                    if (addClass1 != null) {
                        addClass.add(addClass1);
                    }
                }
                addClassAdapter.notifyDataSetChanged();
            };

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }});}}
