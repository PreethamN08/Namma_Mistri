package com.nammamistri.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * SitePhoto Entity - stores metadata for site photos captured or uploaded.
 * The actual image is stored on device storage; we save the file path here.
 */
@Entity(tableName = "site_photos")
public class SitePhoto {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String filePath;    // Absolute path to the image file on device
    private String caption;     // Optional description of the photo
    private String dateTaken;   // Date the photo was taken/added (dd/MM/yyyy)
    private String category;    // Category: "Foundation", "Walls", "Roof", etc.

    // Constructor
    public SitePhoto(String filePath, String caption, String dateTaken, String category) {
        this.filePath = filePath;
        this.caption = caption;
        this.dateTaken = dateTaken;
        this.category = category;
    }

    // --- Getters and Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }

    public String getDateTaken() { return dateTaken; }
    public void setDateTaken(String dateTaken) { this.dateTaken = dateTaken; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
