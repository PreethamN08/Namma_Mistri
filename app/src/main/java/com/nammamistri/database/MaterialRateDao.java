package com.nammamistri.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * MaterialRateDao - Data Access Object for MaterialRate table.
 * Provides methods to manage material price records.
 */
@Dao
public interface MaterialRateDao {

    // Insert a new material rate
    @Insert
    long insertRate(MaterialRate rate);

    // Update an existing material rate
    @Update
    void updateRate(MaterialRate rate);

    // Delete a material rate
    @Delete
    void deleteRate(MaterialRate rate);

    // Get all material rates ordered by name
    @Query("SELECT * FROM material_rates ORDER BY materialName ASC")
    List<MaterialRate> getAllRates();

    // Get rate for a specific material by name
    @Query("SELECT * FROM material_rates WHERE materialName = :name LIMIT 1")
    MaterialRate getRateByName(String name);

    // Get count of rates (used to check if defaults need to be inserted)
    @Query("SELECT COUNT(*) FROM material_rates")
    int getRateCount();
}
