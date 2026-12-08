package com.example.nacion_appdevay2627;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.nacion_appdevay2627.databinding.ItemStationCardBinding;
import java.util.ArrayList;
import java.util.List;
import android.graphics.Color;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Workstation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        Workstation station = items.get(position);
        holder.binding.tvCardStationName.setText(station.getStationCode() + " - " +
                station.getLabRoom());
        String status = station.getStatus();
    holder.binding.tvCardStatus.setText("Status: "+ status);

        if (status.equalsIgnoreCase("Ready")){
            holder.binding.tvCardStatus.setTextColor(Color.GREEN);
        } else if (status.equalsIgnoreCase("Needs Check")){
            holder.binding.tvCardStatus.setTextColor(Color.rgb(255,191,0));
        } else if (status.equalsIgnoreCase("Issue Logged")){
            holder.binding.tvCardStatus.setTextColor(Color.RED);
        }

        holder.binding.tvCardNote.setText(station.getIssueNote());
        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {
        final ItemStationCardBinding binding;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
