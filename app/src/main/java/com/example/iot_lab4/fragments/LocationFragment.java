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
import com.example.iot_lab4.adapters.LocationAdapter;
import com.example.iot_lab4.api.RetrofitClient;
import com.example.iot_lab4.api.WeatherApiService;
import com.example.iot_lab4.models.Location;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LocationFragment extends Fragment {

    private EditText etBuscarLocation;
    private Button btnBuscar;
    private RecyclerView recyclerViewLocations;
    private LocationAdapter adapter;
    private WeatherApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_location, container, false);

        // Inicializar vistas
        etBuscarLocation = view.findViewById(R.id.etBuscarLocation);
        btnBuscar = view.findViewById(R.id.btnBuscar);
        recyclerViewLocations = view.findViewById(R.id.recyclerViewLocations);

        // Inicializar API
        apiService = RetrofitClient.getApiService();

        // Configurar RecyclerView y Adapter
        adapter = new LocationAdapter(location -> {
            // Al hacer clic en una ubicación, copiar su ID
            Toast.makeText(getContext(), "ID: " + location.getId() + " - " + location.getName(),
                    Toast.LENGTH_LONG).show();
        });

        recyclerViewLocations.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewLocations.setAdapter(adapter);

        // Configurar botón de búsqueda
        btnBuscar.setOnClickListener(v -> buscarLocaciones());

        return view;
    }

    private void buscarLocaciones() {
        String query = etBuscarLocation.getText().toString().trim();

        if (query.isEmpty()) {
            Toast.makeText(getContext(), "Ingrese una ubicación", Toast.LENGTH_SHORT).show();
            return;
        }

        // Llamada a la API
        Call<List<Location>> call = apiService.searchLocations(WeatherApiService.API_KEY, query);

        call.enqueue(new Callback<List<Location>>() {
            @Override
            public void onResponse(Call<List<Location>> call, Response<List<Location>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Location> locations = response.body();

                    if (locations.isEmpty()) {
                        Toast.makeText(getContext(), "No se encontraron resultados",
                                Toast.LENGTH_SHORT).show();
                        adapter.clearList();
                    } else {
                        adapter.setLocationList(locations);
                        Toast.makeText(getContext(),
                                "Se encontraron " + locations.size() + " resultados",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Error en la respuesta del servidor",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Location>> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}