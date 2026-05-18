package com.nammamistri.labor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nammamistri.R;
import com.nammamistri.database.WageEntry;

import java.util.List;

/**
 * WageEntryAdapter - RecyclerView adapter for displaying wage/attendance history.
 *
 * Each item shows:
 *   - Date of work
 *   - Attendance status (Present / Absent)
 *   - Amount paid on that day
 *   - Optional notes
 */
public class WageEntryAdapter extends RecyclerView.Adapter<WageEntryAdapter.WageViewHolder> {

    private final List<WageEntry> entries;

    public WageEntryAdapter(List<WageEntry> entries) {
        this.entries = entries;
    }

    @NonNull
    @Override
    public WageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_wage_entry, parent, false);
        return new WageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WageViewHolder holder, int position) {
        WageEntry entry = entries.get(position);
        holder.bind(entry);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    /**
     * ViewHolder for wage entry items.
     */
    static class WageViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvDate;
        private final TextView tvAttendance;
        private final TextView tvAmountPaid;
        private final TextView tvNotes;

        public WageViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate       = itemView.findViewById(R.id.tv_entry_date);
            tvAttendance = itemView.findViewById(R.id.tv_attendance);
            tvAmountPaid = itemView.findViewById(R.id.tv_amount_paid);
            tvNotes      = itemView.findViewById(R.id.tv_entry_notes);
        }

        public void bind(WageEntry entry) {
            tvDate.setText(entry.getDate());

            // Show attendance status with color
            if (entry.isPresent()) {
                tvAttendance.setText("✓ Present");
                tvAttendance.setTextColor(itemView.getContext()
                        .getResources().getColor(R.color.green_paid, null));
            } else {
                tvAttendance.setText("✗ Absent");
                tvAttendance.setTextColor(itemView.getContext()
                        .getResources().getColor(R.color.red_balance, null));
            }

            // Show amount paid
            if (entry.getAmountPaid() > 0) {
                tvAmountPaid.setText(String.format("Paid: ₹%.0f", entry.getAmountPaid()));
                tvAmountPaid.setVisibility(View.VISIBLE);
            } else {
                tvAmountPaid.setVisibility(View.GONE);
            }

            // Show notes if available
            if (entry.getNotes() != null && !entry.getNotes().isEmpty()) {
                tvNotes.setText(entry.getNotes());
                tvNotes.setVisibility(View.VISIBLE);
            } else {
                tvNotes.setVisibility(View.GONE);
            }
        }
    }
}
