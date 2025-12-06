package com.example.voice;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
public class MainActivity2 extends AppCompatActivity {
    EditText editTitle, editDescription;
    Button btnSave;

    DatabaseReference databaseReference;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        btnSave = findViewById(R.id.btnSave);

        // Firebase database reference to "posts" node
        databaseReference = FirebaseDatabase.getInstance().getReference("announcements");

        btnSave.setOnClickListener(v -> savePost());
    }

    private void savePost() {
        String title = editTitle.getText().toString().trim();
        String description = editDescription.getText().toString().trim();

        if (TextUtils.isEmpty(title)) {
            editTitle.setError("Title required");
            return;
        }

        if (TextUtils.isEmpty(description)) {
            editDescription.setError("Description required");
            return;
        }

        // Create a unique ID for the post
        String postId = databaseReference.push().getKey();

        if (postId == null) {
            Toast.makeText(this, "Error generating post ID", Toast.LENGTH_SHORT).show();
            return;
        }

        Data post = new Data(postId, title, description);

        // Save post object to Firebase under "posts/postId"
        databaseReference.child(postId).setValue(post)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(MainActivity2.this, "Post saved successfully", Toast.LENGTH_SHORT).show();
                    editTitle.setText("");
                    editDescription.setText("");
                })
                .addOnFailureListener(e -> Toast.makeText(MainActivity2.this, "Failed to save post: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

