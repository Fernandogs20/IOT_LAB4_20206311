package com.example.iot_lab4.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.models.SportsResponse;

import java.util.ArrayList;
import java.util.List;

public class SportsAdapter extends RecyclerView.Adapter<SportsAdapter.SportsViewHolder> {

    private List<SportsResponse.Football> sportsList;

    public SportsAdapter() {
        this.sportsList = new ArrayList<>();
    }

    @NonNull
    @Override
    public SportsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sport, parent, false);
        return new SportsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SportsViewHolder holder, int position) {
        SportsResponse.Football football = sportsList.get(position);
        holder.bind(football);
    }

    @Override
    public int getItemCount() {
        return sportsList.size();
    }

    public void setSportsList(List<SportsResponse.Football> sports) {
        this.sportsList = sports;
        notifyDataSetChanged();
    }

    public void clearList() {
        this.sportsList.clear();
        notifyDataSetChanged();
    }

    class SportsViewHolder extends RecyclerView.ViewHolder {

        private TextView tvMatch;
        private TextView tvTournament;
        private TextView tvStadium;
        private TextView tvCountry;
        private TextView tvStartTime;

        public SportsViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMatch = itemView.findViewById(R.id.tvMatch);
            tvTournament = itemView.findViewById(R.id.tvTournament);
            tvStadium = itemView.findViewById(R.id.tvStadium);
            tvCountry = itemView.findViewById(R.id.tvCountry);
            tvStartTime = itemView.findViewById(R.id.tvStartTime);
        }

        public void bind(SportsResponse.Football football) {
            tvMatch.setText(football.getMatch());
            tvTournament.setText(football.getTournament());
            tvStadium.setText("Estadio: " + football.getStadium());
            tvCountry.setText("País: " + football.getCountry());
            tvStartTime.setText("Inicio: " + football.getStart());
        }
    }
}