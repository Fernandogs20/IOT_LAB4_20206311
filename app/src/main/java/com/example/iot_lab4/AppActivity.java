package com.example.iot_lab4;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import android.os.Bundle;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AppActivity extends AppCompatActivity {

    private NavController navController;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app);

        // Configurar Navigation Component
        navController = Navigation.findNavController(this, R.id.nav_host_fragment);
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        // Vincular BottomNavigationView con NavController
        NavigationUI.setupWithNavController(bottomNavigationView, navController);
    }

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }

    /**
     * Manejar el botón atrás para limpiar el backstack de fragmentos
     */
    @Override
    public void onBackPressed() {
        // Si estamos en el fragmento inicial, salir de AppActivity
        if (navController.getCurrentDestination().getId() == R.id.locationFragment) {
            finish();
        } else {
            // Navegar hacia atrás
            super.onBackPressed();
        }
    }
}