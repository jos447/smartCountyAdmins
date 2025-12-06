package com.example.voice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BizzAdapter extends RecyclerView.Adapter<BizzAdapter.ViewHolder> {
    private ArrayList<Bizz> bizzes;

    public BizzAdapter(ArrayList<Bizz> bizzes) {
        this.bizzes = bizzes;
    }

    @NonNull
    @Override
    public BizzAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card5, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BizzAdapter.ViewHolder holder, int position) {
        Bizz bizz = bizzes.get(position);
        holder.ownerName.setText(bizz.getOwner());
        holder.businessName.setText(bizz.getName());
        holder.idNumber.setText(bizz.getNumber());
        holder.location.setText(bizz.getLocation());
        holder.type.setText(bizz.getType());
        holder.kraPin.setText(bizz.getKra());
        holder.employees.setText(bizz.getEmployee());
    }

    @Override
    public int getItemCount() {
        return bizzes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView ownerName, businessName, idNumber, location, type, kraPin, employees;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ownerName = itemView.findViewById(R.id.owner);
            businessName = itemView.findViewById(R.id.bizz);
            idNumber = itemView.findViewById(R.id.ownerId);
            location = itemView.findViewById(R.id.location);
            type = itemView.findViewById(R.id.type);
            kraPin = itemView.findViewById(R.id.kra);
            employees = itemView.findViewById(R.id.employees);
        }
    }
}
