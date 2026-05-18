package com.nammamistri.rates;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nammamistri.R;
import com.nammamistri.database.AppDatabase;
import com.nammamistri.database.MaterialRate;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * RatesActivity - View and edit current material prices.
 *
 * Shows a list of materials with their current rates.
 * Users can tap any item to edit the price.
 * Default rates are inserted on first launch.
 */
public class RatesActivity extends AppCompatActivity implements RatesAdapter.OnRateEditListener {

    private RecyclerView recyclerRates;
    private RatesAdapter ratesAdapter;
    private List<MaterialRate> ratesList = new ArrayList<>();

    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rates);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Material Rates");
        }

        database = AppDatabase.getInstance(this);

        // Setup RecyclerView
        recyclerRates = findViewById(R.id.recycler_rates);
        recyclerRates.setLayoutManager(new LinearLayoutManager(this));
        ratesAdapter = new RatesAdapter(ratesList, this);
        recyclerRates.setAdapter(ratesAdapter);

        // Load rates (insert defaults if first time)
        loadRates();
    }

    /**
     * Loads material rates from database.
     * Inserts default rates if the table is empty (first launch).
     */
    private void loadRates() {
        executor.execute(() -> {
            int count = database.materialRateDao().getRateCount();

            // Insert default rates on first launch
            if (count == 0) {
                insertDefaultRates();
            }

            List<MaterialRate> rates = database.materialRateDao().getAllRates();
            runOnUiThread(() -> {
                ratesList.clear();
                ratesList.addAll(rates);
                ratesAdapter.notifyDataSetChanged();
            });
        });
    }

    /**
     * Inserts default material rates for common construction materials.
     * These are approximate rates - users should update them to local prices.
     */
    private void insertDefaultRates() {
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        MaterialRate[] defaults = {
            new MaterialRate("Brick",        8.0,    "per piece",        today),
            new MaterialRate("Cement",       380.0,  "per 50kg bag",     today),
            new MaterialRate("Sand",         1500.0, "per cubic meter",  today),
            new MaterialRate("Steel (TMT)",  65.0,   "per kg",           today),
            new MaterialRate("Aggregate",    1200.0, "per cubic meter",  today),
            new MaterialRate("Tiles",        45.0,   "per sq ft",        today),
            new MaterialRate("Paint",        250.0,  "per litre",        today),
            new MaterialRate("Plywood",      80.0,   "per sq ft",        today),
        };

        for (MaterialRate rate : defaults) {
            database.materialRateDao().insertRate(rate);
        }
    }

    /**
     * Called when user taps "Edit" on a rate item.
     * Updates the rate in the database.
     */
    @Override
    public void onRateEdit(MaterialRate rate, double newRate) {
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        rate.setRate(newRate);
        rate.setLastUpdated(today);

        executor.execute(() -> {
            database.materialRateDao().updateRate(rate);
            runOnUiThread(() -> {
                Toast.makeText(this, rate.getMaterialName() + " rate updated!", Toast.LENGTH_SHORT).show();
                ratesAdapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
