package com.example.iot_lab4.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.adapters.SportsAdapter;
import com.example.iot_lab4.api.RetrofitClient;
import com.example.iot_lab4.api.WeatherApiService;
import com.example.iot_lab4.models.SportsResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DeportesFragment extends Fragment {

    private EditText etLocation;
    private Button btnBuscar;
    private RecyclerView recyclerViewDeportes;
    private SportsAdapter adapter;
    private WeatherApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_deportes, container, false);

        // Inicializar vistas
        etLocation = view.findViewById(R.id.etLocation);
        btnBuscar = view.findViewById(R.id.btnBuscar);
        recyclerViewDeportes = view.findViewById(R.id.recyclerViewDeportes);

        // Inicializar API
        apiService = RetrofitClient.getApiService();

        // Configurar RecyclerView y Adapter
        adapter = new SportsAdapter();
        recyclerViewDeportes.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewDeportes.setAdapter(adapter);

        // Configurar botón de búsqueda
        btnBuscar.setOnClickListener(v -> buscarDeportes());

        return view;
    }

    private void buscarDeportes() {
        String location = etLocation.getText().toString().trim();

        if (location.isEmpty()) {
            Toast.makeText(getContext(), "Ingrese una ubicación", Toast.LENGTH_SHORT).show();
            return;
        }

        // Llamada a la API
        Call<SportsResponse> call = apiService.getSports(WeatherApiService.API_KEY, location);

        call.enqueue(new Callback<SportsResponse>() {
            @Override
            public void onResponse(Call<SportsResponse> call, Response<SportsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    SportsResponse sportsResponse = response.body();

                    if (sportsResponse.getFootball() != null && !sportsResponse.getFootball().isEmpty()) {
                        adapter.setSportsList(sportsResponse.getFootball());
                        Toast.makeText(getContext(),
                                "Se encontraron " + sportsResponse.getFootball().size() + " partidos",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        adapter.clearList();
                        Toast.makeText(getContext(), "No se encontró información de football",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Error en la respuesta del servidor",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SportsResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}