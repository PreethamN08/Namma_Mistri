package com.nammamistri.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * MaterialRate Entity - stores current market prices for construction materials.
 * Users can update these rates to reflect local market prices.
 */
@Entity(tableName = "material_rates")
public class MaterialRate {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String materialName;  // e.g., "Brick", "Cement", "Sand", "Steel"
    private double rate;          // Price per unit
    private String unit;          // Unit: "per piece", "per bag", "per cubic meter", etc.
    private String lastUpdated;   // Date when rate was last updated

    // Constructor
    public MaterialRate(String materialName, double rate, String unit, String lastUpdated) {
        this.materialName = materialName;
        this.rate = rate;
        this.unit = unit;
        this.lastUpdated = lastUpdated;
    }

    // --- Getters and Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMaterialName() { return materialName; }
    public void setMaterialName(String materialName) { this.materialName = materialName; }

    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }
}
