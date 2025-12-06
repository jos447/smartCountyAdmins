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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    private List<Post> postList;
    private DatabaseReference postsRef = FirebaseDatabase.getInstance().getReference("posts");

    public PostAdapter(List<Post> postList) {
        this.postList = postList;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.card1, parent, false);
        return new PostViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = postList.get(position);

        holder.textView.setText(post.getMessage());

        // Decode Base64 to Bitmap
        try {
            byte[] bytes = Base64.decode(post.getImage(), Base64.DEFAULT);
            Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
            holder.imageView.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Set like count
        holder.textLikeCount.setText(String.valueOf(post.getLikeCount()));

        // Like button click
        holder.btnLike.setOnClickListener(v -> {
            int newLikeCount = post.getLikeCount() + 1;
            post.setLikeCount(newLikeCount);
            holder.textLikeCount.setText(String.valueOf(newLikeCount));

            // Update Firebase
            if (post.getId() != null) {
                postsRef.child(post.getId()).child("likeCount").setValue(newLikeCount);
            }
        });
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    static class PostViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        Button btnLike;
        TextView textLikeCount;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.postImage);
            textView = itemView.findViewById(R.id.postMessage);
            btnLike = itemView.findViewById(R.id.btnLike);
            textLikeCount = itemView.findViewById(R.id.textLikeCount);
        }
    }
}
