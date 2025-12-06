package com.example.voice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Fadapter extends RecyclerView.Adapter<Fadapter.MyViewHolder>{
    Context context;

    public Fadapter(Context context, ArrayList<Feedbackz> list) {
        this.context = context;
        this.list = list;
    }

    ArrayList<Feedbackz>list;
    @NonNull
    @Override
    public Fadapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.userent,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Fadapter.MyViewHolder holder, int position) {
        Feedbackz feedbackz=list.get(position);
        holder.t1.setText(feedbackz.getIssue());
        holder.t2.setText(feedbackz.getIssue());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder  extends RecyclerView.ViewHolder{
        TextView t1,t2;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            t1=itemView.findViewById(R.id.topic);
            t2=itemView.findViewById(R.id.issue);
        }
    }
}
