package com.example.forher.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BatteryReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // This receiver is registered to listen to battery changes
        // The BatteryMonitoringService handles the logic
        String action = intent.getAction();
        if (Intent.ACTION_BATTERY_LOW.equals(action)) {
            // Battery is low - service will handle this
        } else if (Intent.ACTION_BATTERY_CHANGED.equals(action)) {
            // Battery changed - service will handle this
        }
    }
}


