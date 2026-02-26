package com.example.forher.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.example.forher.data.entity.EmergencyContact;

import java.util.List;

@Dao
public interface EmergencyContactDao {
    @Query("SELECT * FROM emergency_contacts")
    LiveData<List<EmergencyContact>> getAllContacts();
    
    @Query("SELECT * FROM emergency_contacts WHERE userId = :userId")
    LiveData<List<EmergencyContact>> getContactsByUserId(long userId);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertContact(EmergencyContact contact);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertContacts(List<EmergencyContact> contacts);
    
    @Update
    void updateContact(EmergencyContact contact);
    
    @Delete
    void deleteContact(EmergencyContact contact);
    
    @Query("DELETE FROM emergency_contacts")
    void deleteAllContacts();
}


