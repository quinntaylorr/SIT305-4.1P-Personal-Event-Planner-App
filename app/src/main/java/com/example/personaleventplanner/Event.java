package com.example.personaleventplanner;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// This class was structured with the help of AI (Claude)
// It helped me understand how @Entity creates a database table from a class
@Entity(tableName = "events")
public class Event {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String category;
    public String location;
    public String dateTime;

    public Event(String title, String category, String location, String dateTime) {
        this.title = title;
        this.category = category;
        this.location = location;
        this.dateTime = dateTime;
    }
}