package com.example.forher.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "emergency_contacts")
public class EmergencyContact {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public long userId;
    public String name;
    public String phoneNumber;
    public String relationship;
    public boolean isPrimary;
    
    public EmergencyContact() {
        this.isPrimary = false;
    }
}


