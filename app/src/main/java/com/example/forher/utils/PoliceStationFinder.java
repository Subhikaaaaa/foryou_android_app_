package com.example.forher.utils;

import android.location.Location;
import android.util.Log;

import com.example.forher.data.dao.PoliceStationDao;
import com.example.forher.data.entity.PoliceStation;
import com.google.android.gms.maps.model.LatLng;

import java.util.ArrayList;
import java.util.List;

public class PoliceStationFinder {
    private static final String TAG = "PoliceStationFinder";
    
    /**
     * Calculate distance between two locations in kilometers
     */
    public static double calculateDistance(LatLng point1, LatLng point2) {
        Location loc1 = new Location("");
        loc1.setLatitude(point1.latitude);
        loc1.setLongitude(point1.longitude);
        
        Location loc2 = new Location("");
        loc2.setLatitude(point2.latitude);
        loc2.setLongitude(point2.longitude);
        
        return loc1.distanceTo(loc2) / 1000.0; // Convert to kilometers
    }
    
    /**
     * Find police stations within radius
     */
    public static List<PoliceStation> findNearestStations(
            List<PoliceStation> stations, 
            LatLng currentLocation, 
            double radiusKm) {
        List<PoliceStation> nearbyStations = new ArrayList<>();
        
        for (PoliceStation station : stations) {
            LatLng stationLocation = new LatLng(station.latitude, station.longitude);
            double distance = calculateDistance(currentLocation, stationLocation);
            
            if (distance <= radiusKm) {
                station.distance = distance;
                nearbyStations.add(station);
            }
        }
        
        // Sort by distance
        nearbyStations.sort((s1, s2) -> 
            Double.compare(s1.distance, s2.distance));
        
        return nearbyStations;
    }
    

    public static List<PoliceStation> getMockPoliceStations(LatLng center) {
        List<PoliceStation> stations = new ArrayList<>();
        
        // Create 5 mock stations around the center
        double offset = 0.05; // Approximately 5km
        String[] names = {"Main Police Station", "South Police Station", 
                         "North Police Station", "East Police Station", "West Police Station"};
        
        double[][] offsets = {
            {0, 0},
            {-offset, 0},
            {offset, 0},
            {0, -offset},
            {0, offset}
        };
        
        for (int i = 0; i < names.length; i++) {
            PoliceStation station = new PoliceStation();
            station.name = names[i];
            station.address = "Sample Address " + (i + 1);
            station.phoneNumber = "100" + i;
            station.latitude = center.latitude + offsets[i][0];
            station.longitude = center.longitude + offsets[i][1];
            station.distance = calculateDistance(center, new LatLng(station.latitude, station.longitude));
            stations.add(station);
        }
        
        return stations;
    }
}


