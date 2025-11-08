package com.example.forher.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.forher.data.dao.ChatMessageDao;
import com.example.forher.data.dao.EmergencyContactDao;
import com.example.forher.data.dao.PoliceStationDao;
import com.example.forher.data.dao.SOSHistoryDao;
import com.example.forher.data.dao.UserDao;
import com.example.forher.data.entity.ChatMessage;
import com.example.forher.data.entity.EmergencyContact;
import com.example.forher.data.entity.PoliceStation;
import com.example.forher.data.entity.SOSHistory;
import com.example.forher.data.entity.User;

@Database(
    entities = {
        User.class,
        EmergencyContact.class,
        SOSHistory.class,
        ChatMessage.class,
        PoliceStation.class
    },
    version = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract EmergencyContactDao emergencyContactDao();
    public abstract SOSHistoryDao sosHistoryDao();
    public abstract ChatMessageDao chatMessageDao();
    public abstract PoliceStationDao policeStationDao();
    
    private static volatile AppDatabase INSTANCE;
    
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        "forher_database"
                    )
                    .allowMainThreadQueries() // For simplicity, but should use background thread in production
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}


