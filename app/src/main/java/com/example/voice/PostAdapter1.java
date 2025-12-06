package com.example.voice;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PostAdapter1 extends RecyclerView.Adapter<PostAdapter1.PostViewHolder> {

    private List<Post1> postList;
    private final android.content.Context context;

    public PostAdapter1(android.content.Context context, List<Post1> postList) {
        this.context = context;
        this.postList = postList;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post1 post = postList.get(position);

        holder.tvTitle.setText(post.getText());
        holder.tvDescription.setText(post.getLocation());
        holder.tvStatus.setText(post.getStatus());

        // Timestamp
        if (post.getTimestamp() > 0) {
            String dateStr = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    .format(new Date(post.getTimestamp()));
            holder.tvTimestamp.setText(dateStr);
        } else {
            holder.tvTimestamp.setText("");
        }

        // Image
        if (post.getImageUrl() != null && !post.getImageUrl().isEmpty()) {
            try {
                byte[] decodedBytes = Base64.decode(post.getImageUrl(), Base64.DEFAULT);
                Bitmap bitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
                holder.ivImage.setImageBitmap(bitmap);
            } catch (Exception e) {
                holder.ivImage.setImageResource(R.drawable.img);
            }
        } else {
            holder.ivImage.setImageResource(R.drawable.img);
        }

        // Approve button
        holder.btnApprove.setOnClickListener(v -> {
            updateStatus(post, "reviewed");
            Toast.makeText(context, "Post approved!", Toast.LENGTH_SHORT).show();
        });

        // Working button
        holder.btnWorking.setOnClickListener(v -> {
            updateStatus(post, "working on");
            Toast.makeText(context, "Status updated to working on", Toast.LENGTH_SHORT).show();
        });

        // Started button
        holder.btnStarted.setOnClickListener(v -> {
            updateStatus(post, "started");
            Toast.makeText(context, "Status updated to started", Toast.LENGTH_SHORT).show();
        });

        // Delete button
        holder.btnDelete.setOnClickListener(v -> {
            DatabaseReference postsRef = FirebaseDatabase.getInstance().getReference("posts");
            DatabaseReference approvedRef = FirebaseDatabase.getInstance().getReference("ApprovedPosts");

            if (post.getId() != null) {
                postsRef.child(post.getId()).removeValue();
                approvedRef.child(post.getId()).removeValue();
                Toast.makeText(context, "Post deleted successfully!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateStatus(Post1 post, String newStatus) {
        DatabaseReference postsRef = FirebaseDatabase.getInstance().getReference("posts");
        DatabaseReference approvedRef = FirebaseDatabase.getInstance().getReference("ApprovedPosts");

        if (post.getId() != null) {
            postsRef.child(post.getId()).child("status").setValue(newStatus);
            approvedRef.child(post.getId()).child("status").setValue(newStatus);
        }
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    public static class PostViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle, tvDescription, tvStatus, tvTimestamp;
        Button btnApprove, btnWorking, btnStarted, btnDelete;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivApprovedImage);
            tvTitle = itemView.findViewById(R.id.tvApprovedTitle);
            tvDescription = itemView.findViewById(R.id.tvApprovedDescription);
            tvStatus = itemView.findViewById(R.id.tvApprovedStatus);
            tvTimestamp = itemView.findViewById(R.id.tvApprovedTimestamp);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnWorking = itemView.findViewById(R.id.btnWorking);
            btnStarted = itemView.findViewById(R.id.btnStarted);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
