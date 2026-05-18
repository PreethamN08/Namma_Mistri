package com.nammamistri.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * WorkerDao - Data Access Object for Worker table.
 * Provides methods to insert, update, delete, and query workers.
 */
@Dao
public interface WorkerDao {

    // Insert a new worker into the database
    @Insert
    long insertWorker(Worker worker);

    // Update an existing worker's details
    @Update
    void updateWorker(Worker worker);

    // Delete a worker (also deletes their wage entries due to CASCADE)
    @Delete
    void deleteWorker(Worker worker);

    // Get all workers ordered by name
    @Query("SELECT * FROM workers ORDER BY name ASC")
    List<Worker> getAllWorkers();

    // Get a single worker by ID
    @Query("SELECT * FROM workers WHERE id = :workerId")
    Worker getWorkerById(int workerId);

    // Search workers by name (case-insensitive)
    @Query("SELECT * FROM workers WHERE name LIKE '%' || :searchQuery || '%'")
    List<Worker> searchWorkers(String searchQuery);
}
