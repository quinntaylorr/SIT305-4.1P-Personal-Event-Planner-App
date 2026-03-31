package com.example.personaleventplanner;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // find the bottom nav bar
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        // find the fragment container
        NavHostFragment host = (NavHostFragment)
                getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);

        // get the nav controller and connect it to the bottom bar
        NavController controller = host.getNavController();
        NavigationUI.setupWithNavController(bottomNav, controller);
    }
}