package com.example.voice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class MainActivity4 extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    EditText etTitle, etDescription, etLocation, etStartDate, etEndDate;
    Button btnUploadImage, btnSubmit,btn4;
    ImageView imagePreview;
    String imageBase64 = "";  // Store base64 string here

    DatabaseReference databaseReference;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);  // Replace with your layout filename if different

        // Initialize views
        etTitle = findViewById(R.id.projectTitle);
        etDescription = findViewById(R.id.projectDescription);
        etLocation = findViewById(R.id.projectLocation);
        etStartDate = findViewById(R.id.projectStartDate);
        etEndDate = findViewById(R.id.projectEndDate);
        btnUploadImage = findViewById(R.id.buttonUploadImage);
        btnSubmit = findViewById(R.id.buttonSubmitProject);
        btn4 = findViewById(R.id.buttonProject);
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity4.this, MainActivity10.class);
                startActivity(intent);
            }
        });
        imagePreview = findViewById(R.id.imagePreview);

        databaseReference = FirebaseDatabase.getInstance().getReference("government_projects");

        btnUploadImage.setOnClickListener(v -> openImageChooser());

        btnSubmit.setOnClickListener(v -> submitProject());
    }

    private void openImageChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null){
            Uri imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                imagePreview.setVisibility(View.VISIBLE);
                imagePreview.setImageBitmap(bitmap);

                // Convert bitmap to base64 string
                imageBase64 = encodeImageToBase64(bitmap);

            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String encodeImageToBase64(Bitmap bitmap){
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // Compress to JPEG with 70% quality to reduce size - adjust as needed
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
        byte[] imageBytes = baos.toByteArray();
        return Base64.encodeToString(imageBytes, Base64.DEFAULT);
    }

    private void submitProject() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String startDate = etStartDate.getText().toString().trim();
        String endDate = etEndDate.getText().toString().trim();

        if(title.isEmpty() || description.isEmpty() || location.isEmpty() || startDate.isEmpty() || endDate.isEmpty()){
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a unique key for each project
        String projectId = databaseReference.push().getKey();

        if(projectId == null){
            Toast.makeText(this, "Error generating project ID", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a project object
        GovernmentProject project = new GovernmentProject(
                projectId,
                title,
                description,
                location,
                startDate,
                endDate,
                imageBase64 // This may be empty if no image selected
        );

        // Save to Firebase
        databaseReference.child(projectId).setValue(project)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(MainActivity4.this, "Project uploaded successfully", Toast.LENGTH_SHORT).show();
                    clearForm();
                })
                .addOnFailureListener(e -> Toast.makeText(MainActivity4.this, "Failed to upload project", Toast.LENGTH_SHORT).show());
    }

    private void clearForm(){
        etTitle.setText("");
        etDescription.setText("");
        etLocation.setText("");
        etStartDate.setText("");
        etEndDate.setText("");
        imagePreview.setImageBitmap(null);
        imagePreview.setVisibility(View.GONE);
        imageBase64 = "";
    }

    // Model class for project
    public static class GovernmentProject {
        public String projectId;
        public String title;
        public String description;
        public String location;
        public String startDate;
        public String endDate;
        public String imageBase64;

        // Default constructor required for Firebase
        public GovernmentProject() {}

        public GovernmentProject(String projectId, String title, String description,
                                 String location, String startDate, String endDate, String imageBase64) {
            this.projectId = projectId;
            this.title = title;
            this.description = description;
            this.location = location;
            this.startDate = startDate;
            this.endDate = endDate;
            this.imageBase64 = imageBase64;
        }
    }
}
