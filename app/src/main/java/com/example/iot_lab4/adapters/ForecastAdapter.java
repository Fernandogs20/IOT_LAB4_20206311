package com.example.iot_lab4.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.iot_lab4.R;
import com.example.iot_lab4.models.ForecastDay;

import java.util.ArrayList;
import java.util.List;

public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder> {

    private List<ForecastDay> forecastList;
    private String locationName;

    public ForecastAdapter() {
        this.forecastList = new ArrayList<>();
    }

    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_forecast, parent, false);
        return new ForecastViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        ForecastDay forecast = forecastList.get(position);
        holder.bind(forecast, locationName);
    }

    @Override
    public int getItemCount() {
        return forecastList.size();
    }

    public void setForecastList(List<ForecastDay> forecasts, String location) {
        this.forecastList = forecasts;
        this.locationName = location;
        notifyDataSetChanged();
    }

    public void clearList() {
        this.forecastList.clear();
        notifyDataSetChanged();
    }

    class ForecastViewHolder extends RecyclerView.ViewHolder {

        private TextView tvForecastDate;
        private TextView tvWeatherCondition;
        private TextView tvMaxTemp;
        private TextView tvMinTemp;
        private TextView tvLocationInfo;
        private ImageView ivWeatherIcon;

        public ForecastViewHolder(@NonNull View itemView) {
            super(itemView);
            tvForecastDate = itemView.findViewById(R.id.tvForecastDate);
            tvWeatherCondition = itemView.findViewById(R.id.tvWeatherCondition);
            tvMaxTemp = itemView.findViewById(R.id.tvMaxTemp);
            tvMinTemp = itemView.findViewById(R.id.tvMinTemp);
            tvLocationInfo = itemView.findViewById(R.id.tvLocationInfo);
            ivWeatherIcon = itemView.findViewById(R.id.ivWeatherIcon);
        }

        public void bind(ForecastDay forecast, String location) {
            tvForecastDate.setText(forecast.getDate());
            tvWeatherCondition.setText(forecast.getDay().getCondition().getText());
            tvMaxTemp.setText(String.format("%.1f°C", forecast.getDay().getMaxTempC()));
            tvMinTemp.setText(String.format("%.1f°C", forecast.getDay().getMinTempC()));
            tvLocationInfo.setText("Location: " + (location != null ? location : "N/A"));

            // Cargar imagen del clima con Glide
            String iconUrl = "https:" + forecast.getDay().getCondition().getIcon();
            Glide.with(itemView.getContext())
                    .load(iconUrl)
                    .placeholder(R.drawable.ic_weather)
                    .error(R.drawable.ic_weather)
                    .into(ivWeatherIcon);
        }
    }
}