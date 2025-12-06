package com.example.voice;



import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostAdapter11 extends RecyclerView.Adapter<PostAdapter11.VH> {
    private final List<Post11> list;
    private final Context ctx;
    private final String currentUserName;

    public PostAdapter11(List<Post11> list, Context ctx) {
        this.list = list;
        this.ctx = ctx;
        if (ctx instanceof Activity) {
            Intent intent = ((Activity) ctx).getIntent();
            currentUserName = intent != null ? intent.getStringExtra("username") : "anonymous";
        } else {
            currentUserName = "anonymous";
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_post1, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Post11 p = list.get(position);
        holder.userTv.setText(p.userName != null ? p.userName : "unknown");
        holder.contentTv.setText(p.content != null ? p.content : "");
        holder.likesTv.setText(String.valueOf(p.likes));

        if (p.imageBase64 != null && !p.imageBase64.isEmpty()) {
            try {
                byte[] bytes = Base64.decode(p.imageBase64, Base64.DEFAULT);
                Glide.with(ctx).asBitmap().load(bytes).into(holder.imageIv);
                holder.imageIv.setVisibility(View.VISIBLE);
            } catch (Exception e) {
                holder.imageIv.setVisibility(View.GONE);
            }
        } else {
            holder.imageIv.setVisibility(View.GONE);
        }

        holder.likeBtn.setOnClickListener(v -> {
            DatabaseReference postRef = FirebaseDatabase.getInstance()
                    .getReference("chat")
                    .child(p.id);

            DatabaseReference likedByRef = postRef.child("likedBy").child(currentUserName);

            likedByRef.get().addOnSuccessListener(snapshot -> {
                if (snapshot.exists()) {
                    Toast.makeText(ctx, "You already liked this post", Toast.LENGTH_SHORT).show();
                } else {
                    postRef.child("likes").get().addOnSuccessListener(likeSnap -> {
                        Long current = likeSnap.getValue(Long.class);
                        long newVal = (current != null) ? current + 1 : 1;
                        postRef.child("likes").setValue((int) newVal);
                        likedByRef.setValue(true);
                        Toast.makeText(ctx, "Liked!", Toast.LENGTH_SHORT).show();
                    });
                }
            });
        });

        holder.commentBtn.setOnClickListener(v -> showCommentDialog(p.id));

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(ctx, PostDetailActivity.class);
            i.putExtra("postId", p.id);
            i.putExtra("userName", p.userName);
            i.putExtra("content", p.content);
            i.putExtra("imageBase64", p.imageBase64);
            i.putExtra("likes", p.likes);
            i.putExtra("createdAt", p.createdAt);
            if (!(ctx instanceof Activity)) i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
        });

        holder.commentsRecycler.setLayoutManager(new LinearLayoutManager(ctx));
        DatabaseReference commentsRef = FirebaseDatabase.getInstance()
                .getReference("chat")
                .child(p.id)
                .child("comments");

        commentsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<Comment> commentList = new ArrayList<>();
                for (DataSnapshot snap : snapshot.getChildren()) {
                    Comment c = snap.getValue(Comment.class);
                    if (c != null) commentList.add(c);
                }

                holder.commentCountTv.setText(commentList.size() + " comments");

                if (commentList.isEmpty()) {
                    holder.commentsRecycler.setVisibility(View.GONE);
                } else {
                    holder.commentsRecycler.setVisibility(View.VISIBLE);
                    holder.commentsRecycler.setAdapter(new CommentsAdapter(commentList));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void showCommentDialog(String postId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(ctx);
        builder.setTitle("Add a Comment");

        final EditText input = new EditText(ctx);
        input.setHint("Type your comment...");
        builder.setView(input);

        builder.setPositiveButton("Send", (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(ctx, "Comment cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            DatabaseReference commentRef = FirebaseDatabase.getInstance()
                    .getReference("chat")
                    .child(postId)
                    .child("comments")
                    .push();

            Map<String, Object> comment = new HashMap<>();
            comment.put("id", commentRef.getKey());
            comment.put("userName", currentUserName);
            comment.put("text", text);
            comment.put("createdAt", System.currentTimeMillis());

            commentRef.setValue(comment)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(ctx, "Comment added", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(ctx, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView userTv, contentTv, likesTv, commentCountTv;
        ImageView imageIv;
        Button likeBtn, commentBtn;
        RecyclerView commentsRecycler;

        VH(@NonNull View itemView) {
            super(itemView);
            userTv = itemView.findViewById(R.id.tvUser);
            contentTv = itemView.findViewById(R.id.tvContent);
            likesTv = itemView.findViewById(R.id.tvLikes);
            imageIv = itemView.findViewById(R.id.ivImage);
            likeBtn = itemView.findViewById(R.id.btnLike);
            commentBtn = itemView.findViewById(R.id.btnComment);
            commentCountTv = itemView.findViewById(R.id.tvCommentCount);
            commentsRecycler = itemView.findViewById(R.id.commentsRecyclerView);
        }
    }
}
