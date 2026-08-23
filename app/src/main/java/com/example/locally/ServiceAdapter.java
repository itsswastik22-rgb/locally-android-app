package com.example.locally;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {

    Context context;
    List<ServiceModel> list;
    List<ServiceModel> fullList;

    public ServiceAdapter(Context context, List<ServiceModel> list) {
        this.context = context;
        this.list = list;
        this.fullList = new ArrayList<>(list);
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_service, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        ServiceModel model = list.get(position);
        holder.name.setText(model.getName());

        // Dynamic top accent colors
        String service = model.getName();

        if (service.equalsIgnoreCase("Electrician")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#42A5F5"));

        } else if (service.equalsIgnoreCase("Plumber")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#66BB6A"));

        } else if (service.equalsIgnoreCase("Carpenter")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#FFA726"));

        } else if (service.equalsIgnoreCase("AC Repair")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#29B6F6"));

        } else if (service.equalsIgnoreCase("Interior Designer")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#AB47BC"));

        } else if (service.equalsIgnoreCase("Painting")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#EC407A"));

        } else if (service.equalsIgnoreCase("Pest Control")) {
            holder.topAccent.setBackgroundColor(Color.parseColor("#8D6E63"));

        } else {
            holder.topAccent.setBackgroundColor(Color.parseColor("#4FC3F7"));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, Activity_Service.class);
            intent.putExtra("service", model.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void filter(String text) {

        list.clear();

        if (text.isEmpty()) {
            list.addAll(fullList);
        } else {
            text = text.toLowerCase();

            for (ServiceModel item : fullList) {
                if (item.getName().toLowerCase().contains(text)) {
                    list.add(item);
                }
            }
        }

        notifyDataSetChanged();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView name;
        View topAccent;

        public ViewHolder(View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.serviceName);
            topAccent = itemView.findViewById(R.id.topAccent);
        }
    }
}