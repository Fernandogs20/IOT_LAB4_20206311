package com.example.iot_lab4.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.models.Location;

import java.util.ArrayList;
import java.util.List;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.LocationViewHolder> {

    private List<Location> locationList;
    private OnLocationClickListener listener;

    public interface OnLocationClickListener {
        void onLocationClick(Location location);
    }

    public LocationAdapter(OnLocationClickListener listener) {
        this.locationList = new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_location, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        Location location = locationList.get(position);
        holder.bind(location);
    }

    @Override
    public int getItemCount() {
        return locationList.size();
    }

    public void setLocationList(List<Location> locations) {
        this.locationList = locations;
        notifyDataSetChanged();
    }

    public void clearList() {
        this.locationList.clear();
        notifyDataSetChanged();
    }

    class LocationViewHolder extends RecyclerView.ViewHolder {

        private TextView tvLocationName;
        private TextView tvLocationRegion;
        private TextView tvLocationCountry;
        private TextView tvLocationId;
        private TextView tvLocationCoords;

        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLocationName = itemView.findViewById(R.id.tvLocationName);
            tvLocationRegion = itemView.findViewById(R.id.tvLocationRegion);
            tvLocationCountry = itemView.findViewById(R.id.tvLocationCountry);
            tvLocationId = itemView.findViewById(R.id.tvLocationId);
            tvLocationCoords = itemView.findViewById(R.id.tvLocationCoords);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onLocationClick(locationList.get(position));
                }
            });
        }

        public void bind(Location location) {
            tvLocationName.setText(location.getName());
            tvLocationRegion.setText(location.getRegion());
            tvLocationCountry.setText(location.getCountry());
            tvLocationId.setText(String.valueOf(location.getId()));
            tvLocationCoords.setText("Lat: " + location.getLat() + ", Lon: " + location.getLon());
        }
    }
}