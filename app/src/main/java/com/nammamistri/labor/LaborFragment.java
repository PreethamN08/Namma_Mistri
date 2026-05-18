package com.nammamistri.labor;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nammamistri.R;
import com.nammamistri.database.AppDatabase;
import com.nammamistri.database.Worker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * LaborFragment - Worker management and wage tracking screen.
 *
 * Shows a list of all workers with their daily wage and balance due.
 * Users can:
 *   - Add new workers (FAB button)
 *   - Tap a worker to view/add wage entries
 *   - See total wages owed at a glance
 */
public class LaborFragment extends Fragment implements WorkerAdapter.OnWorkerClickListener {

    private RecyclerView recyclerView;
    private WorkerAdapter workerAdapter;
    private TextView tvEmptyState;
    private TextView tvTotalWorkers;

    // Background thread executor for database operations
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private AppDatabase database;
    private List<Worker> workerList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_labor, container, false);

        // Initialize database
        database = AppDatabase.getInstance(requireContext());

        // Setup RecyclerView
        recyclerView = view.findViewById(R.id.recycler_workers);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize adapter with empty list
        workerAdapter = new WorkerAdapter(workerList, this);
        recyclerView.setAdapter(workerAdapter);

        // Empty state message
        tvEmptyState = view.findViewById(R.id.tv_empty_state);
        tvTotalWorkers = view.findViewById(R.id.tv_total_workers);

        // FAB to add new worker
        FloatingActionButton fabAddWorker = view.findViewById(R.id.fab_add_worker);
        fabAddWorker.setOnClickListener(v -> {
            // Open AddWorkerActivity
            Intent intent = new Intent(getContext(), AddWorkerActivity.class);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Reload workers every time the fragment becomes visible
        // (handles returning from AddWorkerActivity)
        loadWorkers();
    }

    /**
     * Load all workers from the database on a background thread,
     * then update the UI on the main thread.
     */
    private void loadWorkers() {
        executor.execute(() -> {
            List<Worker> workers = database.workerDao().getAllWorkers();

            // Update UI on main thread
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    workerList.clear();
                    workerList.addAll(workers);
                    workerAdapter.notifyDataSetChanged();

                    // Show/hide empty state
                    if (workers.isEmpty()) {
                        tvEmptyState.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                        tvTotalWorkers.setText("No workers added yet");
                    } else {
                        tvEmptyState.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                        tvTotalWorkers.setText("Total Workers: " + workers.size());
                    }
                });
            }
        });
    }

    /**
     * Called when a worker card is tapped.
     * Opens AddWageActivity to view/add wage entries for that worker.
     */
    @Override
    public void onWorkerClick(Worker worker) {
        Intent intent = new Intent(getContext(), AddWageActivity.class);
        intent.putExtra("worker_id", worker.getId());
        intent.putExtra("worker_name", worker.getName());
        startActivity(intent);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
