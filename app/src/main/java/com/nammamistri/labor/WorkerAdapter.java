package com.nammamistri.labor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nammamistri.R;
import com.nammamistri.database.Worker;

import java.util.List;

/**
 * WorkerAdapter - RecyclerView adapter for displaying the list of workers.
 *
 * Each item shows:
 *   - Worker name and role
 *   - Daily wage rate
 *   - A click listener to open wage details
 */
public class WorkerAdapter extends RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder> {

    private final List<Worker> workerList;
    private final OnWorkerClickListener clickListener;

    /**
     * Interface for handling worker item clicks.
     * Implemented by LaborFragment.
     */
    public interface OnWorkerClickListener {
        void onWorkerClick(Worker worker);
    }

    public WorkerAdapter(List<Worker> workerList, OnWorkerClickListener clickListener) {
        this.workerList = workerList;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public WorkerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the worker item layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_worker, parent, false);
        return new WorkerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WorkerViewHolder holder, int position) {
        Worker worker = workerList.get(position);
        holder.bind(worker, clickListener);
    }

    @Override
    public int getItemCount() {
        return workerList.size();
    }

    /**
     * ViewHolder - holds references to views in each worker list item.
     */
    static class WorkerViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvWorkerName;
        private final TextView tvWorkerRole;
        private final TextView tvDailyWage;
        private final TextView tvInitial; // Circle avatar with first letter

        public WorkerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWorkerName = itemView.findViewById(R.id.tv_worker_name);
            tvWorkerRole = itemView.findViewById(R.id.tv_worker_role);
            tvDailyWage  = itemView.findViewById(R.id.tv_daily_wage);
            tvInitial    = itemView.findViewById(R.id.tv_initial);
        }

        /**
         * Bind worker data to the views.
         */
        public void bind(Worker worker, OnWorkerClickListener listener) {
            tvWorkerName.setText(worker.getName());
            tvWorkerRole.setText(worker.getRole() != null ? worker.getRole() : "Worker");
            tvDailyWage.setText(String.format("₹%.0f/day", worker.getDailyWage()));

            // Show first letter of name as avatar
            if (worker.getName() != null && !worker.getName().isEmpty()) {
                tvInitial.setText(String.valueOf(worker.getName().charAt(0)).toUpperCase());
            }

            // Set click listener on the whole item
            itemView.setOnClickListener(v -> listener.onWorkerClick(worker));
        }
    }
}
