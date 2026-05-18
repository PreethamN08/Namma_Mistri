package com.nammamistri.rates;

import android.app.AlertDialog;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nammamistri.R;
import com.nammamistri.database.MaterialRate;

import java.util.List;

/**
 * RatesAdapter - RecyclerView adapter for displaying material rates.
 *
 * Each item shows:
 *   - Material name
 *   - Current rate and unit
 *   - Last updated date
 *   - Edit button to update the price
 */
public class RatesAdapter extends RecyclerView.Adapter<RatesAdapter.RateViewHolder> {

    private final List<MaterialRate> rates;
    private final OnRateEditListener editListener;

    /**
     * Interface for handling rate edit actions.
     */
    public interface OnRateEditListener {
        void onRateEdit(MaterialRate rate, double newRate);
    }

    public RatesAdapter(List<MaterialRate> rates, OnRateEditListener editListener) {
        this.rates = rates;
        this.editListener = editListener;
    }

    @NonNull
    @Override
    public RateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_material_rate, parent, false);
        return new RateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RateViewHolder holder, int position) {
        MaterialRate rate = rates.get(position);
        holder.bind(rate, editListener);
    }

    @Override
    public int getItemCount() {
        return rates.size();
    }

    /**
     * ViewHolder for material rate items.
     */
    static class RateViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvMaterialName;
        private final TextView tvRate;
        private final TextView tvUnit;
        private final TextView tvLastUpdated;

        public RateViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMaterialName = itemView.findViewById(R.id.tv_material_name);
            tvRate         = itemView.findViewById(R.id.tv_rate);
            tvUnit         = itemView.findViewById(R.id.tv_unit);
            tvLastUpdated  = itemView.findViewById(R.id.tv_last_updated);
        }

        public void bind(MaterialRate rate, OnRateEditListener listener) {
            tvMaterialName.setText(rate.getMaterialName());
            tvRate.setText(String.format("₹%.2f", rate.getRate()));
            tvUnit.setText(rate.getUnit());
            tvLastUpdated.setText("Updated: " + rate.getLastUpdated());

            // Tap anywhere on the item to edit the rate
            itemView.setOnClickListener(v -> showEditDialog(rate, listener));
        }

        /**
         * Shows an input dialog to update the material rate.
         */
        private void showEditDialog(MaterialRate rate, OnRateEditListener listener) {
            EditText input = new EditText(itemView.getContext());
            input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            input.setText(String.valueOf(rate.getRate()));
            input.setHint("Enter new rate in ₹");
            input.selectAll();

            // Add padding to the input
            int padding = (int) (16 * itemView.getContext().getResources().getDisplayMetrics().density);
            input.setPadding(padding, padding, padding, padding);

            new AlertDialog.Builder(itemView.getContext())
                    .setTitle("Update " + rate.getMaterialName() + " Rate")
                    .setMessage("Current: ₹" + rate.getRate() + " " + rate.getUnit())
                    .setView(input)
                    .setPositiveButton("Update", (dialog, which) -> {
                        String newRateStr = input.getText().toString().trim();
                        if (!newRateStr.isEmpty()) {
                            try {
                                double newRate = Double.parseDouble(newRateStr);
                                if (newRate > 0) {
                                    rate.setRate(newRate);
                                    listener.onRateEdit(rate, newRate);
                                    // Update displayed rate immediately
                                    tvRate.setText(String.format("₹%.2f", newRate));
                                }
                            } catch (NumberFormatException e) {
                                // Invalid input - ignore
                            }
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        }
    }
}
