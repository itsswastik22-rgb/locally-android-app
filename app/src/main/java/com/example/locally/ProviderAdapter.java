package com.example.locally;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProviderAdapter extends RecyclerView.Adapter<ProviderAdapter.ViewHolder> {

    Context context;
    List<ProviderModel> list;
    String serviceName;

    public ProviderAdapter(Context context, List<ProviderModel> list, String serviceName) {
        this.context = context;
        this.list = list;
        this.serviceName = serviceName;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_provider, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        ProviderModel model = list.get(position);
        holder.name.setText(model.getName());
        if (holder.phone != null) {
            holder.phone.setText(model.getPhone());
        }
        holder.rating.setText("⭐ " + model.getRating());
        holder.location.setText("📍 " + model.getArea());
        holder.price.setText("Starts at ₹" + model.getPrice());
        holder.bookBtn.setOnClickListener(v -> {
            openBooking(model);
        });


        holder.itemView.setOnClickListener(v -> {
            openBooking(model);


            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100)
                    .withEndAction(() ->
                            v.animate().scaleX(1f).scaleY(1f).setDuration(100)
                    );
        });
    }

    private void openBooking(ProviderModel model) {
        Intent intent = new Intent(context, Activity_Booking.class);
        intent.putExtra("provider", model.getName());
        intent.putExtra("service", serviceName);
        context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, phone, rating, location, price;
        Button bookBtn;

        ViewHolder(View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.providerName);


            phone = itemView.findViewById(R.id.providerPhone);

            rating = itemView.findViewById(R.id.rating);
            location = itemView.findViewById(R.id.location);
            price = itemView.findViewById(R.id.price);

            bookBtn = itemView.findViewById(R.id.bookBtn);
        }
    }
}