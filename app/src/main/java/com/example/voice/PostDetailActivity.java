/*package com.example.civicvoice;

import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class PostDetailActivity extends AppCompatActivity {
    TextView userTv, contentTv, likesTv;
    ImageView imageIv;
    RecyclerView commentsRv;
    EditText commentEdit;
    Button addCommentBtn;

    String postId;
    DatabaseReference commentsRef;

    CommentsAdapter commentsAdapter;
    List<Comment> commentList = new ArrayList<>();
    DatabaseReference postsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_detail);

        userTv = findViewById(R.id.detailUser);
        contentTv = findViewById(R.id.detailContent);
        likesTv = findViewById(R.id.detailLikes);
        imageIv = findViewById(R.id.detailImage);
        commentsRv = findViewById(R.id.commentsRecycler);
        commentEdit = findViewById(R.id.commentEdit);
        addCommentBtn = findViewById(R.id.addCommentBtn);

        commentsRv.setLayoutManager(new LinearLayoutManager(this));
        commentsAdapter = new CommentsAdapter(commentList);
        commentsRv.setAdapter(commentsAdapter);

        postId = getIntent().getStringExtra("postId");
        String user = getIntent().getStringExtra("userName");
        String content = getIntent().getStringExtra("content");
        String imageBase64 = getIntent().getStringExtra("imageBase64");
        int likes = getIntent().getIntExtra("likes", 0);

        userTv.setText(user != null ? user : "unknown");
        contentTv.setText(content != null ? content : "");
        likesTv.setText(String.valueOf(likes));
        if (imageBase64 != null && !imageBase64.isEmpty()) {
            try {
                byte[] bytes = Base64.decode(imageBase64, Base64.DEFAULT);
                Glide.with(this).asBitmap().load(bytes).into(imageIv);
                imageIv.setVisibility(android.view.View.VISIBLE);
            } catch (Exception e) {
                imageIv.setVisibility(android.view.View.GONE);
            }
        } else {
            imageIv.setVisibility(android.view.View.GONE);
        }

        if (postId == null) {
            Toast.makeText(this, "Invalid post", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        postsRef = FirebaseDatabase.getInstance().getReference("posts").child(postId);
        commentsRef = FirebaseDatabase.getInstance().getReference("comments").child(postId);

        loadComments();

        addCommentBtn.setOnClickListener(v -> {
            String text = commentEdit.getText().toString().trim();
            if (text.isEmpty()) return;
            // simple comment model: username stored as "anonymous" if not provided
            String curUser = "anonymous";
            // Ideally: get logged user from SharedPreferences or intent
            // For demo we check intent
            String possibleUser = getIntent().getStringExtra("username");
            if (possibleUser != null) curUser = possibleUser;
            Comment c = new Comment();
            c.userName = curUser;
            c.content = text;
            c.createdAt = System.currentTimeMillis();
            commentsRef.push().setValue(c, (error, ref) -> {
                if (error == null) {
                    commentEdit.setText("");
                    // listener will update UI
                } else {
                    Toast.makeText(PostDetailActivity.this, "Comment failed: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void loadComments() {
        commentsRef.orderByChild("createdAt").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                commentList.clear();
                for (DataSnapshot s : snapshot.getChildren()) {
                    Comment c = s.getValue(Comment.class);
                    if (c != null) commentList.add(c);
                }
                commentsAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(PostDetailActivity.this, "Failed to load comments: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // simple comment class used locally (you may already have a shared model)
    public static class Comment {
        public String userName;
        public String content;
        public long createdAt;
        public Comment() {}
    }

}*/
package com.example.voice;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class PostDetailActivity extends AppCompatActivity {
    TextView userTv, contentTv, likesTv, commentCountTv;
    ImageView imageIv;
    RecyclerView commentsRv;
    EditText commentEdit;
    Button addCommentBtn;

    String postId;
    DatabaseReference commentsRef;
    DatabaseReference postsRef;

    CommentsAdapter commentsAdapter;
    List<Comment> commentList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_detail);

        // UI initialization
        userTv = findViewById(R.id.detailUser);
        contentTv = findViewById(R.id.detailContent);
        likesTv = findViewById(R.id.detailLikes);
        imageIv = findViewById(R.id.detailImage);
        commentsRv = findViewById(R.id.commentsRecycler);
        commentEdit = findViewById(R.id.commentEdit);
        addCommentBtn = findViewById(R.id.addCommentBtn);
        commentCountTv = findViewById(R.id.commentCountTextView); // Add this TextView in XML

        // Recycler setup
        commentsRv.setLayoutManager(new LinearLayoutManager(this));
        commentsAdapter = new CommentsAdapter(commentList);
        commentsRv.setAdapter(commentsAdapter);

        // Intent data
        postId = getIntent().getStringExtra("postId");
        String user = getIntent().getStringExtra("userName");
        String content = getIntent().getStringExtra("content");
        String imageBase64 = getIntent().getStringExtra("imageBase64");
        int likes = getIntent().getIntExtra("likes", 0);

        
        userTv.setText(user != null ? user : "unknown");
        contentTv.setText(content != null ? content : "");
        likesTv.setText(String.valueOf(likes));

        if (imageBase64 != null && !imageBase64.isEmpty()) {
            try {
                byte[] bytes = Base64.decode(imageBase64, Base64.DEFAULT);
                Glide.with(this).asBitmap().load(bytes).into(imageIv);
                imageIv.setVisibility(View.VISIBLE);
            } catch (Exception e) {
                imageIv.setVisibility(View.GONE);
            }
        } else {
            imageIv.setVisibility(View.GONE);
        }

        if (postId == null) {
            Toast.makeText(this, "Invalid post", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Firebase references
        postsRef = FirebaseDatabase.getInstance().getReference("posts").child(postId);
        commentsRef = FirebaseDatabase.getInstance().getReference("comments").child(postId);

        // Load comments
        loadComments();

        // Add comment
        addCommentBtn.setOnClickListener(v -> {
            String text = commentEdit.getText().toString().trim();
            if (text.isEmpty()) return;

            String curUser = getIntent().getStringExtra("username");
            if (curUser == null) curUser = "anonymous";

            DatabaseReference newCommentRef = commentsRef.push();
            String commentId = newCommentRef.getKey();

            Comment c = new Comment(commentId, curUser, text, System.currentTimeMillis());

            newCommentRef.setValue(c, (error, ref) -> {
                if (error == null) {
                    commentEdit.setText("");
                } else {
                    Toast.makeText(PostDetailActivity.this, "Comment failed: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void loadComments() {
        commentsRef.orderByChild("createdAt").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                commentList.clear();
                for (DataSnapshot s : snapshot.getChildren()) {
                    Comment c = s.getValue(Comment.class);
                    if (c != null) commentList.add(c);
                }
                commentsAdapter.notifyDataSetChanged();
                commentCountTv.setText(commentList.size() + " comments");
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(PostDetailActivity.this, "Failed to load comments: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
