package com.nammamistri.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * WageEntryDao - Data Access Object for WageEntry table.
 * Provides methods to manage daily attendance and wage records.
 */
@Dao
public interface WageEntryDao {

    // Insert a new wage entry
    @Insert
    long insertWageEntry(WageEntry wageEntry);

    // Update an existing wage entry
    @Update
    void updateWageEntry(WageEntry wageEntry);

    // Delete a wage entry
    @Delete
    void deleteWageEntry(WageEntry wageEntry);

    // Get all wage entries for a specific worker, ordered by date descending
    @Query("SELECT * FROM wage_entries WHERE workerId = :workerId ORDER BY date DESC")
    List<WageEntry> getEntriesForWorker(int workerId);

    // Get all wage entries (for all workers)
    @Query("SELECT * FROM wage_entries ORDER BY date DESC")
    List<WageEntry> getAllEntries();

    // Calculate total days present for a worker
    @Query("SELECT COUNT(*) FROM wage_entries WHERE workerId = :workerId AND present = 1")
    int getTotalDaysPresent(int workerId);

    // Calculate total amount paid to a worker
    // Returns Double (nullable) because SUM returns NULL when there are no rows
    @Query("SELECT COALESCE(SUM(amountPaid), 0) FROM wage_entries WHERE workerId = :workerId")
    double getTotalAmountPaid(int workerId);

    // Get entries for a specific date range
    @Query("SELECT * FROM wage_entries WHERE workerId = :workerId AND date BETWEEN :startDate AND :endDate")
    List<WageEntry> getEntriesForDateRange(int workerId, String startDate, String endDate);
}
