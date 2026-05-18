package com.nammamistri.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * SitePhotoDao - Data Access Object for SitePhoto table.
 * Provides methods to manage site photo records.
 */
@Dao
public interface SitePhotoDao {

    // Insert a new photo record
    @Insert
    long insertPhoto(SitePhoto photo);

    // Update photo details (caption, category)
    @Update
    void updatePhoto(SitePhoto photo);

    // Delete a photo record
    @Delete
    void deletePhoto(SitePhoto photo);

    // Get all photos ordered by date descending (newest first)
    @Query("SELECT * FROM site_photos ORDER BY dateTaken DESC")
    List<SitePhoto> getAllPhotos();

    // Get photos by category
    @Query("SELECT * FROM site_photos WHERE category = :category ORDER BY dateTaken DESC")
    List<SitePhoto> getPhotosByCategory(String category);

    // Get total photo count
    @Query("SELECT COUNT(*) FROM site_photos")
    int getPhotoCount();
}
