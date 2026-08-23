package com.example.locally;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    Context context;
    List<BookingModel> list;

    public BookingAdapter(Context context, List<BookingModel> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_booking, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        BookingModel model = list.get(position);

        holder.service.setText(model.getServiceName());
        holder.provider.setText(model.getProviderName());
        holder.address.setText(model.getAddress());
        holder.dateTime.setText(model.getDateTime());
        holder.status.setText(model.getStatus());
        if (model.getStatus().equals("Completed")) {
            holder.status.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
        } else {
            holder.status.setTextColor(android.graphics.Color.parseColor("#FF9800"));
        }

        holder.cancelBtn.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Cancel Booking")
                    .setMessage("Are you sure you want to cancel this booking?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("bookings");

                        ref.child(model.getId()).removeValue()
                                .addOnSuccessListener(unused -> {


                                    int pos = holder.getAdapterPosition();
                                    if (pos != RecyclerView.NO_POSITION) {
                                        list.remove(pos);
                                        notifyItemRemoved(pos);
                                        notifyItemRangeChanged(pos, list.size());
                                    }

                                    Toast.makeText(context, "Booking Cancelled", Toast.LENGTH_SHORT).show();
                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                });

                    })
                    .setNegativeButton("No", null)
                    .show();
        });


        holder.itemView.setOnClickListener(v -> {
            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100);
            });
        });
        holder.completeBtn.setOnClickListener(v -> {

            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("bookings");

            ref.child(model.getId()).child("status").setValue("Completed")
                    .addOnSuccessListener(unused -> {
                        model.status = "Completed";
                        notifyItemChanged(holder.getAdapterPosition());
                    });
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }


    class ViewHolder extends RecyclerView.ViewHolder {

        TextView service, provider, address, dateTime;
        Button cancelBtn,completeBtn;
        TextView status;

        public ViewHolder(View itemView) {
            super(itemView);

            service = itemView.findViewById(R.id.serviceText);
            provider = itemView.findViewById(R.id.providerText);
            address = itemView.findViewById(R.id.addressText);
            dateTime = itemView.findViewById(R.id.timeText);
            cancelBtn = itemView.findViewById(R.id.cancelBtn);
            completeBtn = itemView.findViewById(R.id.completeBtn);
            status = itemView.findViewById(R.id.statusText);
        }
    }
}