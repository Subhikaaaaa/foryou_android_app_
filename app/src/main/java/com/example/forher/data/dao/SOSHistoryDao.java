package com.example.forher.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.forher.data.entity.SOSHistory;

import java.util.List;

@Dao
public interface SOSHistoryDao {
    @Query("SELECT * FROM sos_history ORDER BY id DESC")
    LiveData<List<SOSHistory>> getAllHistory();
    
    @Query("SELECT * FROM sos_history WHERE category = :category ORDER BY id DESC")
    LiveData<List<SOSHistory>> getHistoryByCategory(String category);
    
    @Query("SELECT * FROM sos_history WHERE id = :id")
    SOSHistory getHistoryById(long id);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertHistory(SOSHistory history);
    
    @Update
    void updateHistory(SOSHistory history);
    
    @Query("DELETE FROM sos_history WHERE id = :id")
    void deleteHistory(long id);
    
    @Query("DELETE FROM sos_history")
    void deleteAllHistory();
}


