package com.example.voice;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity12 extends AppCompatActivity {
    private static final int IMAGE_PICK_CODE = 1000;

    EditText postEditText;
    ImageView previewImage;
    Button chooseBtn, postBtn;
    ProgressBar progressBar;
    RecyclerView recyclerView;
    TextView t1;

    Uri imageUri;
    Bitmap selectedBitmap;
    ExecutorService executor;

    DatabaseReference postsRef;
    PostAdapter11 adapter;
    List<Post11> postList = new ArrayList<>();

    String username;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main12);

        username = getIntent().getStringExtra("username");
        if (username == null) username = "anonymous";

        executor = Executors.newSingleThreadExecutor();

        t1 = findViewById(R.id.textView66);
        t1.setSelected(true);

        postEditText = findViewById(R.id.postEditText);
        previewImage = findViewById(R.id.previewImage);
        chooseBtn = findViewById(R.id.chooseButton);
        postBtn = findViewById(R.id.postButton);
        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PostAdapter11(postList, this);
        recyclerView.setAdapter(adapter);

        postsRef = FirebaseDatabase.getInstance().getReference("chat");

        chooseBtn.setOnClickListener(v -> openImageChooser());
        postBtn.setOnClickListener(v -> postTweet());

        listenForPosts();
    }

    private void openImageChooser() {
        Intent i = new Intent(Intent.ACTION_GET_CONTENT);
        i.setType("image/*");
        startActivityForResult(Intent.createChooser(i, "Select Picture"), IMAGE_PICK_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        try {
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == IMAGE_PICK_CODE && resultCode == Activity.RESULT_OK && data != null) {
                imageUri = data.getData();
                if (imageUri == null) {
                    Toast.makeText(this, "Cannot get selected image", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!isImageSizeValid(imageUri)) {
                    Toast.makeText(this, "Image must be under 1 MB", Toast.LENGTH_SHORT).show();
                    imageUri = null;
                    selectedBitmap = null;
                    previewImage.setImageBitmap(null);
                    previewImage.setVisibility(View.GONE);
                    return;
                }
                try (InputStream input = getContentResolver().openInputStream(imageUri)) {
                    selectedBitmap = BitmapFactory.decodeStream(input);
                    if (selectedBitmap != null) {
                        previewImage.setImageBitmap(selectedBitmap);
                        previewImage.setVisibility(View.VISIBLE);
                    } else {
                        Toast.makeText(this, "Unable to decode image", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(this, "Cannot load image", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, "Image selection failed", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isImageSizeValid(Uri uri) {
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) return false;
            int available = in.available();
            return available <= 1024 * 1024; // <= 1MB
        } catch (Exception e) {
            return false;
        }
    }

    private void postTweet() {
        String text = postEditText.getText().toString().trim();
        if (text.isEmpty() && selectedBitmap == null) {
            Toast.makeText(this, "Write something or pick an image", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        postBtn.setEnabled(false);

        executor.execute(() -> {
            String base64 = null;
            if (selectedBitmap != null) {
                base64 = bitmapToBase64(selectedBitmap);
                if (base64 == null) {
                    runOnUiThread(() -> {
                        Toast.makeText(MainActivity12.this, "Image processing failed", Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                        postBtn.setEnabled(true);
                    });
                    return;
                }
                int bytes = base64.getBytes().length;
                if (bytes > 1024 * 1024) {
                    runOnUiThread(() -> {
                        Toast.makeText(MainActivity12.this, "Image too large after encoding", Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                        postBtn.setEnabled(true);
                    });
                    return;
                }
            }

            long ts = System.currentTimeMillis();
            DatabaseReference newRef = postsRef.push();
            String postId = newRef.getKey();

            Post11 p = new Post11();
            p.id = postId;
            p.userName = username;
            p.content = text;
            p.imageBase64 = base64;
            p.likes = 0;
            p.commentCount = 0;
            p.createdAt = ts;

            newRef.setValue(p, (error, ref) -> runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                postBtn.setEnabled(true);
                if (error == null) {
                    postEditText.setText("");
                    selectedBitmap = null;
                    imageUri = null;
                    previewImage.setImageBitmap(null);
                    previewImage.setVisibility(View.GONE);
                } else {
                    Toast.makeText(MainActivity12.this, "Post failed: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }));
        });
    }

    private String bitmapToBase64(Bitmap bmp) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bmp.compress(Bitmap.CompressFormat.JPEG, 70, baos);
            byte[] bytes = baos.toByteArray();
            return Base64.encodeToString(bytes, Base64.DEFAULT);
        } catch (Exception e) {
            return null;
        }
    }

    private void listenForPosts() {
        postsRef.orderByChild("createdAt").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                postList.clear();
                for (DataSnapshot s : snapshot.getChildren()) {
                    Post11 p = s.getValue(Post11.class);
                    if (p != null) postList.add(p);
                }
                Collections.sort(postList, (a, b) -> Long.compare(b.createdAt, a.createdAt));
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity12.this, "Failed to load posts: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
    }
}
