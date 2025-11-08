package com.example.forher.utils;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.telephony.SmsManager;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;

import com.example.forher.data.AppDatabase;
import com.example.forher.data.dao.EmergencyContactDao;
import com.example.forher.data.entity.EmergencyContact;

import java.util.List;

public class EmergencyHelper {
    
    /**
     * Send emergency SMS to all emergency contacts
     */
    public static void sendEmergencySMS(Context context, String message) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) 
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(context, "SMS permission required", Toast.LENGTH_SHORT).show();
            return;
        }
        
        EmergencyContactDao dao = AppDatabase.getInstance(context).emergencyContactDao();
        
        // Get all emergency contacts
        dao.getAllContacts().observeForever(contacts -> {
            if (contacts != null && !contacts.isEmpty()) {
                SmsManager smsManager = SmsManager.getDefault();
                for (EmergencyContact contact : contacts) {
                    smsManager.sendTextMessage(contact.phoneNumber, null, message, null, null);
                }
                Toast.makeText(context, "Emergency alert sent to " + contacts.size() + " contacts", 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    /**
     * Dial emergency number
     */
    public static void dialEmergency(Context context, String number) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) 
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(context, "Call permission required", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + number));
        context.startActivity(intent);
    }
    
    /**
     * Format location for SMS
     */
    public static String formatLocationForSMS(double latitude, double longitude) {
        String mapsLink = "https://www.google.com/maps?q=" + latitude + "," + longitude;
        return "Location: " + mapsLink;
    }
}


