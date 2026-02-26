package com.example.forher.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sos_history")
public class SOSHistory {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public String category; // POLICE, FIRE, MEDICAL, etc.
    public String description;
    public String location;
    public double latitude;
    public double longitude;
    public String timestamp;
    public String status; // PENDING, IN_PROGRESS, RESOLVED
    public String emergencyType; // AUTO, MANUAL
    public int batteryLevel;
    
    public SOSHistory() {
        this.status = "PENDING";
        this.timestamp = String.valueOf(System.currentTimeMillis());
    }
}


