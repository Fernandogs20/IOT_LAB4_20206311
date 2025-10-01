package com.example.iot_lab4.fragments;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.adapters.ForecastAdapter;
import com.example.iot_lab4.api.RetrofitClient;
import com.example.iot_lab4.api.WeatherApiService;
import com.example.iot_lab4.models.ForecastResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.SENSOR_SERVICE;

public class PronosticoFragment extends Fragment implements SensorEventListener {

    private EditText etLocation, etDays;
    private Button btnBuscar;
    private RecyclerView recyclerViewPronosticos;
    private ForecastAdapter adapter;
    private WeatherApiService apiService;

    // Sensor
    private SensorManager sensorManager;
    private Sensor accelerometer;
    private static final float SHAKE_THRESHOLD = 20.0f;
    private long lastShakeTime = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pronostico, container, false);

        // Inicializar vistas
        etLocation = view.findViewById(R.id.etLocation);
        etDays = view.findViewById(R.id.etDays);
        btnBuscar = view.findViewById(R.id.btnBuscar);
        recyclerViewPronosticos = view.findViewById(R.id.recyclerViewPronosticos);

        // Inicializar API
        apiService = RetrofitClient.getApiService();

        // Configurar RecyclerView y Adapter
        adapter = new ForecastAdapter();
        recyclerViewPronosticos.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewPronosticos.setAdapter(adapter);

        // Configurar sensor
        setupAccelerometer();

        // Configurar botón de búsqueda
        btnBuscar.setOnClickListener(v -> buscarPronosticos());

        return view;
    }

    private void setupAccelerometer() {
        sensorManager = (SensorManager) requireActivity().getSystemService(SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }
    }

    private void buscarPronosticos() {
        String location = etLocation.getText().toString().trim();
        String daysStr = etDays.getText().toString().trim();

        if (location.isEmpty() || daysStr.isEmpty()) {
            Toast.makeText(getContext(), "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int days;
        try {
            days = Integer.parseInt(daysStr);
            if (days < 1 || days > 14) {
                Toast.makeText(getContext(), "Los días deben estar entre 1 y 14",
                        Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Ingrese un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Llamada a la API - usar id: si es un ID numérico
        String query = "id:" + location;
        Call<ForecastResponse> call = apiService.getForecast(WeatherApiService.API_KEY, query, days);

        call.enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ForecastResponse forecastResponse = response.body();
                    String locationName = forecastResponse.getLocation().getName();

                    adapter.setForecastList(
                            forecastResponse.getForecast().getForecastday(),
                            locationName
                    );

                    Toast.makeText(getContext(), "Pronóstico cargado", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Error: Verifique el ID de ubicación",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            double acceleration = Math.sqrt(x * x + y * y + z * z);

            long currentTime = System.currentTimeMillis();

            // Detectar agitación
            if (acceleration > SHAKE_THRESHOLD &&
                    (currentTime - lastShakeTime) > 1000) {
                lastShakeTime = currentTime;
                showUndoDialog();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // No necesario implementar
    }

    private void showUndoDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Deshacer acción")
                .setMessage("¿Desea eliminar los últimos pronósticos obtenidos?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    adapter.clearList();
                    etLocation.setText("");
                    etDays.setText("");
                    Toast.makeText(getContext(), "Pronósticos eliminados", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }
}