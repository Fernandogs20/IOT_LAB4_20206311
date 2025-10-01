package com.example.iot_lab4.api;

import com.example.iot_lab4.models.ForecastResponse;
import com.example.iot_lab4.models.Location;
import com.example.iot_lab4.models.SportsResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApiService {

    String API_KEY = "30a2c3275bc3456ba38160745250305";

    /**
     * Método GET 1: Búsqueda de locaciones
     */
    @GET("v1/search.json")
    Call<List<Location>> searchLocations(
            @Query("key") String apiKey,
            @Query("q") String query
    );

    /**
     * Método GET 2: Pronóstico del clima
     */
    @GET("v1/forecast.json")
    Call<ForecastResponse> getForecast(
            @Query("key") String apiKey,
            @Query("q") String location,
            @Query("days") int days
    );

    /**
     * Método GET 3: Información de deportes
     */
    @GET("v1/sports.json")
    Call<SportsResponse> getSports(
            @Query("key") String apiKey,
            @Query("q") String location
    );
}