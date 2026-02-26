package com.example.forher.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "police_stations")
public class PoliceStation {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public String name;
    public String address;
    public String phoneNumber;
    public double latitude;
    public double longitude;
    public double distance;
    public String placeId;
    public long lastUpdated;
    
    public PoliceStation() {
        this.distance = Double.MAX_VALUE;
        this.lastUpdated = System.currentTimeMillis();
    }
}


