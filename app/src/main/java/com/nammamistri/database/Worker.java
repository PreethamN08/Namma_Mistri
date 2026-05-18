package com.nammamistri.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Worker Entity - represents a construction worker in the database.
 * Each worker has a name, daily wage rate, and optional phone number.
 */
@Entity(tableName = "workers")
public class Worker {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;        // Worker's full name
    private double dailyWage;   // Daily wage in rupees
    private String phone;       // Optional phone number
    private String role;        // Role: Mason, Helper, Carpenter, etc.

    // Constructor
    public Worker(String name, double dailyWage, String phone, String role) {
        this.name = name;
        this.dailyWage = dailyWage;
        this.phone = phone;
        this.role = role;
    }

    // --- Getters and Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getDailyWage() { return dailyWage; }
    public void setDailyWage(double dailyWage) { this.dailyWage = dailyWage; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
