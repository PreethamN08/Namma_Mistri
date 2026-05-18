package com.nammamistri;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nammamistri.calculator.CalculatorFragment;
import com.nammamistri.labor.LaborFragment;
import com.nammamistri.photos.PhotosFragment;
import com.nammamistri.rates.RatesActivity;

/**
 * MainActivity - The main entry point of NammaMistri app.
 *
 * Uses a BottomNavigationView to switch between three main sections:
 * 1. Calculator - Material quantity estimator
 * 2. Labor     - Worker attendance and wage tracker
 * 3. Photos    - Site photo gallery
 *
 * The toolbar has a "Rates" menu item to open the material rates screen.
 */
public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Load the Calculator fragment by default when app starts
        if (savedInstanceState == null) {
            loadFragment(new CalculatorFragment());
        }

        // Handle bottom navigation item clicks
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int itemId = item.getItemId();

            if (itemId == R.id.nav_calculator) {
                selectedFragment = new CalculatorFragment();
            } else if (itemId == R.id.nav_labor) {
                selectedFragment = new LaborFragment();
            } else if (itemId == R.id.nav_photos) {
                selectedFragment = new PhotosFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the toolbar menu (shows "Rates" button)
        getMenuInflater().inflate(R.menu.menu_calculator, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_rates) {
            // Open the Material Rates screen
            startActivity(new Intent(this, RatesActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Replace the current fragment with the selected one.
     * @param fragment The fragment to display
     */
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
