package com.example.voice;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.voice.R;
import com.example.voice.Vote;

import java.util.ArrayList;

public class VoteAdapter extends RecyclerView.Adapter<VoteAdapter.viewHolder> {
    private ArrayList<Vote> datalist;

    public VoteAdapter(ArrayList<Vote> datalist) {
        this.datalist = datalist;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.card4, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Vote vote = datalist.get(position);
        holder.t1.setText(vote.getName());
        holder.t2.setText(vote.getId());
        holder.t3.setText(vote.getGenderPosition()); // Make sure you store the actual gender string
        holder.t4.setText(vote.getDob());
    }

    @Override
    public int getItemCount() {
        return datalist.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {
        TextView t1, t2, t3, t4;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            t1 = itemView.findViewById(R.id.nameTextView);
            t2 = itemView.findViewById(R.id.idTextView);
            t3 = itemView.findViewById(R.id.genderTextView);
            t4 = itemView.findViewById(R.id.dobTextView);
        }
    }
}