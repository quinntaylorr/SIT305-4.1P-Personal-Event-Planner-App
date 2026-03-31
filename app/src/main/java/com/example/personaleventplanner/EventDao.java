package com.example.personaleventplanner;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

// AI (Claude) helped me understand why the DAO needs to be an interface
// and how Room auto-generates the SQL from these annotations
@Dao
public interface EventDao {

    @Query("SELECT * FROM events ORDER BY dateTime ASC")
    List<Event> getAllEvents();

    @Query("SELECT * FROM events WHERE id = :eventId")
    Event getEventById(int eventId);

    @Insert
    void insert(Event event);

    @Update
    void update(Event event);

    @Delete
    void delete(Event event);
}