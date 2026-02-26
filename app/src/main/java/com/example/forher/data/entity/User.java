package com.example.forher.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public String name;
    public int age;
    public String gender;
    public String phoneNumber;
    public String bloodGroup;
    public String address;
    public String medicalConditions;
    public String allergies;
    public String photoUri;
    public boolean isProfileComplete;
    
    public User() {
        this.isProfileComplete = false;
    }
}


