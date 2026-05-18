package com.nammamistri.database;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * WageEntry Entity - records daily attendance and wage payment for a worker.
 * Linked to Worker via foreign key (workerId).
 */
@Entity(
    tableName = "wage_entries",
    foreignKeys = @ForeignKey(
        entity = Worker.class,
        parentColumns = "id",
        childColumns = "workerId",
        onDelete = ForeignKey.CASCADE  // Delete entries when worker is deleted
    ),
    indices = {@Index("workerId")}
)
public class WageEntry {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int workerId;       // Foreign key to Worker
    private String date;        // Date of work (format: dd/MM/yyyy)
    private boolean present;    // Was the worker present?
    private double amountPaid;  // Amount paid on this day (0 if not paid yet)
    private String notes;       // Optional notes (e.g., "half day", "overtime")

    // Constructor
    public WageEntry(int workerId, String date, boolean present, double amountPaid, String notes) {
        this.workerId = workerId;
        this.date = date;
        this.present = present;
        this.amountPaid = amountPaid;
        this.notes = notes;
    }

    // --- Getters and Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getWorkerId() { return workerId; }
    public void setWorkerId(int workerId) { this.workerId = workerId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
