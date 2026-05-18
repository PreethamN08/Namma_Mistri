package com.nammamistri.labor;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.nammamistri.R;
import com.nammamistri.database.AppDatabase;
import com.nammamistri.database.Worker;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * AddWorkerActivity - Form to add a new construction worker.
 *
 * Fields:
 *   - Name (required)
 *   - Role (Mason, Helper, Carpenter, Plumber, Electrician, Other)
 *   - Daily Wage in ₹ (required)
 *   - Phone number (optional)
 */
public class AddWorkerActivity extends AppCompatActivity {

    private EditText etName, etWage, etPhone;
    private AutoCompleteTextView spinnerRole;

    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // Available worker roles
    private final String[] ROLES = {
        "Mason", "Helper", "Carpenter", "Plumber",
        "Electrician", "Painter", "Welder", "Other"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_worker);

        // Setup toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Add Worker");
        }

        // Initialize database
        database = AppDatabase.getInstance(this);

        // Initialize views
        etName  = findViewById(R.id.et_worker_name);
        etWage  = findViewById(R.id.et_worker_wage);
        etPhone = findViewById(R.id.et_worker_phone);
        spinnerRole = findViewById(R.id.spinner_role);

        // Setup role dropdown
        ArrayAdapter<String> roleAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_dropdown_item_1line, ROLES);
        spinnerRole.setAdapter(roleAdapter);
        spinnerRole.setText(ROLES[0], false); // Default: Mason

        // Save button
        Button btnSave = findViewById(R.id.btn_save_worker);
        btnSave.setOnClickListener(v -> saveWorker());

        // Cancel button
        Button btnCancel = findViewById(R.id.btn_cancel);
        btnCancel.setOnClickListener(v -> finish());
    }

    /**
     * Validates input and saves the new worker to the database.
     */
    private void saveWorker() {
        String name  = etName.getText().toString().trim();
        String wageStr = etWage.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String role  = spinnerRole.getText().toString().trim();

        // --- Validation ---
        if (TextUtils.isEmpty(name)) {
            etName.setError("Worker name is required");
            etName.requestFocus();
            return;
        }

        if (name.length() < 2) {
            etName.setError("Name must be at least 2 characters");
            etName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(wageStr)) {
            etWage.setError("Daily wage is required");
            etWage.requestFocus();
            return;
        }

        double wage;
        try {
            wage = Double.parseDouble(wageStr);
        } catch (NumberFormatException e) {
            etWage.setError("Enter a valid wage amount");
            etWage.requestFocus();
            return;
        }

        if (wage <= 0) {
            etWage.setError("Wage must be greater than 0");
            etWage.requestFocus();
            return;
        }

        if (wage > 10000) {
            etWage.setError("Wage seems too high. Please verify.");
            etWage.requestFocus();
            return;
        }

        // Create worker object
        Worker worker = new Worker(name, wage, phone.isEmpty() ? null : phone, role);

        // Save to database on background thread
        executor.execute(() -> {
            database.workerDao().insertWorker(worker);

            // Show success message and close activity on main thread
            runOnUiThread(() -> {
                Toast.makeText(this, name + " added successfully!", Toast.LENGTH_SHORT).show();
                finish(); // Go back to LaborFragment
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
