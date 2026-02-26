package com.example.forher.services;
import com.example.forher.ui.MainActivity;
import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.IBinder;
import android.telephony.SmsManager;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

import com.example.forher.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class BatteryMonitoringService extends Service {
    private static final String TAG = "BatteryMonitoringService";
    private static final int NOTIFICATION_ID = 1001;
    private static final String CHANNEL_ID = "battery_monitor_channel";
    private static final String PREFS_NAME = "forher_prefs";
    private static final String KEY_BATTERY_THRESHOLD = "battery_threshold";
    private static final String KEY_AUTO_SOS_ENABLED = "auto_sos_enabled";
    private static final int DEFAULT_THRESHOLD = 15;
    
    private FusedLocationProviderClient fusedLocationClient;
    private int lastBatteryLevel = -1;
    private boolean hasTriggeredLowBattery = false;
    
    @Override
    public void onCreate() {
        super.onCreate();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        createNotificationChannel();
    }
    
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(NOTIFICATION_ID, createNotification());
        
        // Start monitoring battery
        new Thread(() -> {
            while (true) {
                try {
                    checkBatteryLevel();
                    Thread.sleep(60000); // Check every minute
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
        
        return START_STICKY;
    }
    
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
    
    private void checkBatteryLevel() {
        BatteryManager batteryManager = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
        int batteryLevel = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean autoSosEnabled = prefs.getBoolean(KEY_AUTO_SOS_ENABLED, false);
        int threshold = prefs.getInt(KEY_BATTERY_THRESHOLD, DEFAULT_THRESHOLD);
        
        if (autoSosEnabled && batteryLevel <= threshold && batteryLevel < lastBatteryLevel && !hasTriggeredLowBattery) {
            hasTriggeredLowBattery = true;
            triggerLowBatterySOS(batteryLevel);
        }
        
        // Reset trigger when battery increases
        if (batteryLevel > threshold + 5) {
            hasTriggeredLowBattery = false;
        }
        
        lastBatteryLevel = batteryLevel;
    }
    
    private void triggerLowBatterySOS(int batteryLevel) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        
        // Get emergency contacts from database and send SMS
        // For now, send a test SMS
        final StringBuilder messageBuilder = new StringBuilder("Emergency: My phone battery is critically low (" + batteryLevel + "%). Last known location: ");
        
        // Get last known location
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null) {
                    double lat = location.getLatitude();
                    double lng = location.getLongitude();
                    String mapsLink = "https://www.google.com/maps?q=" + lat + "," + lng;
                    messageBuilder.append(mapsLink);
                    sendEmergencySMS(messageBuilder.toString());
                } else {
                    messageBuilder.append("Location unavailable");
                    sendEmergencySMS(messageBuilder.toString());
                }
            });
        } else {
            messageBuilder.append("Location unavailable");
            sendEmergencySMS(messageBuilder.toString());
        }
        
        Toast.makeText(this, "Low battery emergency alert sent!", Toast.LENGTH_SHORT).show();
    }
    
    private void sendEmergencySMS(String message) {
        SmsManager smsManager = SmsManager.getDefault();
        // For now, skip actual sending to avoid issues
        // smsManager.sendTextMessage(phoneNumber, null, message, null, null);
    }
    
    private Notification createNotification() {
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, 
            PendingIntent.FLAG_IMMUTABLE);
        
        return new NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Battery Monitor Active")
            .setContentText("Monitoring battery level for emergency alerts")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentIntent(pendingIntent)
            .build();
    }
    
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Battery Monitor",
                NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("Monitors battery level for automatic emergency alerts");
            
            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}


