package com.example.personaleventplanner;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// AI (Claude) helped me set up this file and understand the singleton pattern
// so that only one database instance runs at a time
@Database(entities = {Event.class}, version = 1)
public abstract class EventDatabase extends RoomDatabase {

    public abstract EventDao eventDao();

    private static EventDatabase db;

    public static EventDatabase getInstance(Context context) {
        if (db == null) {
            db = Room.databaseBuilder(
                    context.getApplicationContext(),
                    EventDatabase.class,
                    "events_db"
            ).allowMainThreadQueries().build();
        }
        return db;
    }
}