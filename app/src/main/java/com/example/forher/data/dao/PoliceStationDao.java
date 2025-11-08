package com.example.forher.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.forher.data.entity.PoliceStation;

import java.util.List;

@Dao
public interface PoliceStationDao {
    @Query("SELECT * FROM police_stations ORDER BY distance ASC")
    LiveData<List<PoliceStation>> getAllStations();
    
    @Query("SELECT * FROM police_stations WHERE distance <= :maxDistance ORDER BY distance ASC")
    LiveData<List<PoliceStation>> getStationsWithinDistance(double maxDistance);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertStation(PoliceStation station);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertStations(List<PoliceStation> stations);
    
    @Query("DELETE FROM police_stations")
    void deleteAllStations();
    
    @Query("DELETE FROM police_stations WHERE lastUpdated < :timestamp")
    void deleteOldStations(long timestamp);
}


