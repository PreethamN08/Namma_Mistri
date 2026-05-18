package com.nammamistri.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * AppDatabase - The main Room database class for NammaMistri.
 *
 * This is a singleton class - only one instance exists throughout the app.
 * It holds all four tables: workers, wage_entries, material_rates, site_photos.
 *
 * How to use:
 *   AppDatabase db = AppDatabase.getInstance(context);
 *   WorkerDao dao = db.workerDao();
 */
@Database(
    entities = {Worker.class, WageEntry.class, MaterialRate.class, SitePhoto.class},
    version = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    // Singleton instance - volatile ensures thread safety
    private static volatile AppDatabase INSTANCE;

    // Database file name
    private static final String DATABASE_NAME = "nammamistri_db";

    // Abstract methods to get DAOs
    public abstract WorkerDao workerDao();
    public abstract WageEntryDao wageEntryDao();
    public abstract MaterialRateDao materialRateDao();
    public abstract SitePhotoDao sitePhotoDao();

    /**
     * Get the singleton database instance.
     * Creates the database if it doesn't exist yet.
     *
     * @param context Application context
     * @return The AppDatabase instance
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                // Double-check locking pattern for thread safety
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME
                    )
                    .fallbackToDestructiveMigration() // For development: recreate DB on version change
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
