/*package com.example.civicvoice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

class CommentsAdapter extends RecyclerView.Adapter<CommentsAdapter.VH> {
    private final List<PostDetailActivity.Comment> list;

    CommentsAdapter(List<PostDetailActivity.Comment> list) { this.list = list; }

    @NonNull
    @Override
    public CommentsAdapter.VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_comment, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CommentsAdapter.VH holder, int position) {
        PostDetailActivity.Comment c = list.get(position);
        holder.userTv.setText(c.userName != null ? c.userName : "anonymous");
        holder.contentTv.setText(c.content != null ? c.content : "");
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView userTv, contentTv;
        VH(@NonNull View itemView) {
            super(itemView);
            userTv = itemView.findViewById(R.id.commentUser);
            contentTv = itemView.findViewById(R.id.commentText);
        }
    }}*/
package com.example.voice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CommentsAdapter extends RecyclerView.Adapter<CommentsAdapter.VH> {
    private final List<Comment> list;

    public CommentsAdapter(List<Comment> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_comment, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Comment c = list.get(position);
        holder.userTv.setText(c.userName != null ? c.userName : "anonymous");
        holder.contentTv.setText(c.text != null ? c.text : "");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView userTv, contentTv;

        VH(@NonNull View itemView) {
            super(itemView);
            userTv = itemView.findViewById(R.id.commentUser);
            contentTv = itemView.findViewById(R.id.commentText);
        }
    }
}


