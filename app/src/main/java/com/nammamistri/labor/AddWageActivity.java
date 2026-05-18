package com.nammamistri.labor;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nammamistri.R;
import com.nammamistri.database.AppDatabase;
import com.nammamistri.database.WageEntry;
import com.nammamistri.database.Worker;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * AddWageActivity - View and add wage/attendance entries for a specific worker.
 *
 * Shows:
 *   - Worker name and daily wage
 *   - Total days worked and total wages earned
 *   - Total amount paid and balance due
 *   - List of all wage entries
 *   - Form to add a new entry
 */
public class AddWageActivity extends AppCompatActivity {

    private int workerId;
    private String workerName;
    private Worker currentWorker;

    // Summary views
    private TextView tvWorkerTitle, tvDaysWorked, tvTotalEarned, tvTotalPaid, tvBalanceDue;

    // Input form views
    private TextView tvSelectedDate;
    private CheckBox cbPresent;
    private EditText etAmountPaid, etNotes;

    // RecyclerView for wage history
    private RecyclerView recyclerWageHistory;
    private WageEntryAdapter wageAdapter;
    private List<WageEntry> wageEntries = new ArrayList<>();

    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // Currently selected date
    private String selectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_wage);

        // Get worker info from intent
        workerId   = getIntent().getIntExtra("worker_id", -1);
        workerName = getIntent().getStringExtra("worker_name");

        if (workerId == -1) {
            Toast.makeText(this, "Error: Worker not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(workerName != null ? workerName : "Worker");
        }

        database = AppDatabase.getInstance(this);

        // Initialize views
        tvWorkerTitle  = findViewById(R.id.tv_worker_title);
        tvDaysWorked   = findViewById(R.id.tv_days_worked);
        tvTotalEarned  = findViewById(R.id.tv_total_earned);
        tvTotalPaid    = findViewById(R.id.tv_total_paid);
        tvBalanceDue   = findViewById(R.id.tv_balance_due);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        cbPresent      = findViewById(R.id.cb_present);
        etAmountPaid   = findViewById(R.id.et_amount_paid);
        etNotes        = findViewById(R.id.et_notes);

        // Set today's date as default
        selectedDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(Calendar.getInstance().getTime());
        tvSelectedDate.setText(selectedDate);

        // Date picker button
        Button btnPickDate = findViewById(R.id.btn_pick_date);
        btnPickDate.setOnClickListener(v -> showDatePicker());

        // Add entry button
        Button btnAddEntry = findViewById(R.id.btn_add_entry);
        btnAddEntry.setOnClickListener(v -> addWageEntry());

        // Setup RecyclerView for wage history
        recyclerWageHistory = findViewById(R.id.recycler_wage_history);
        recyclerWageHistory.setLayoutManager(new LinearLayoutManager(this));
        wageAdapter = new WageEntryAdapter(wageEntries);
        recyclerWageHistory.setAdapter(wageAdapter);

        // Load worker data and wage history
        loadWorkerData();
    }

    /**
     * Load worker details and wage history from database.
     */
    private void loadWorkerData() {
        executor.execute(() -> {
            currentWorker = database.workerDao().getWorkerById(workerId);
            List<WageEntry> entries = database.wageEntryDao().getEntriesForWorker(workerId);
            int daysPresent = database.wageEntryDao().getTotalDaysPresent(workerId);
            double totalPaid = database.wageEntryDao().getTotalAmountPaid(workerId);

            // Calculate total earned based on days present × daily wage
            double totalEarned = currentWorker != null
                    ? daysPresent * currentWorker.getDailyWage()
                    : 0;
            double balance = totalEarned - totalPaid;

            runOnUiThread(() -> {
                if (currentWorker != null) {
                    tvWorkerTitle.setText(currentWorker.getName()
                            + " - ₹" + (int) currentWorker.getDailyWage() + "/day");
                }
                tvDaysWorked.setText(String.valueOf(daysPresent));
                tvTotalEarned.setText(String.format("₹%.0f", totalEarned));
                tvTotalPaid.setText(String.format("₹%.0f", totalPaid));
                tvBalanceDue.setText(String.format("₹%.0f", balance));

                // Color balance red if money is owed
                if (balance > 0) {
                    tvBalanceDue.setTextColor(getResources().getColor(R.color.red_balance, null));
                } else {
                    tvBalanceDue.setTextColor(getResources().getColor(R.color.green_paid, null));
                }

                // Update wage history list
                wageEntries.clear();
                wageEntries.addAll(entries);
                wageAdapter.notifyDataSetChanged();

                // Show/hide empty state for history
                View tvNoHistory = findViewById(R.id.tv_no_history);
                if (entries.isEmpty()) {
                    tvNoHistory.setVisibility(View.VISIBLE);
                    recyclerWageHistory.setVisibility(View.GONE);
                } else {
                    tvNoHistory.setVisibility(View.GONE);
                    recyclerWageHistory.setVisibility(View.VISIBLE);
                }
            });
        });
    }

    /**
     * Shows a date picker dialog to select the work date.
     */
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate = String.format(Locale.getDefault(),
                            "%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    tvSelectedDate.setText(selectedDate);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        // Don't allow future dates
        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        dialog.show();
    }

    /**
     * Validates input and saves a new wage entry to the database.
     */
    private void addWageEntry() {
        boolean isPresent = cbPresent.isChecked();
        String amountStr  = etAmountPaid.getText().toString().trim();
        String notes      = etNotes.getText().toString().trim();

        double amountPaid = 0;
        if (!TextUtils.isEmpty(amountStr)) {
            try {
                amountPaid = Double.parseDouble(amountStr);
                if (amountPaid < 0) {
                    etAmountPaid.setError("Amount cannot be negative");
                    return;
                }
            } catch (NumberFormatException e) {
                etAmountPaid.setError("Enter a valid amount");
                return;
            }
        }

        double finalAmountPaid = amountPaid;
        WageEntry entry = new WageEntry(workerId, selectedDate, isPresent, finalAmountPaid, notes);

        executor.execute(() -> {
            database.wageEntryDao().insertWageEntry(entry);
            runOnUiThread(() -> {
                Toast.makeText(this, "Entry added for " + selectedDate, Toast.LENGTH_SHORT).show();
                // Clear form
                etAmountPaid.setText("");
                etNotes.setText("");
                cbPresent.setChecked(false);
                // Reload data to update summary
                loadWorkerData();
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
