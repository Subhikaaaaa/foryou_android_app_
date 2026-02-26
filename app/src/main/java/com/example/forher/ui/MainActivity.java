package com.example.forher.ui;

import android.Manifest;
import android.content.Context; // Added this import
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
// Note: You may not need this 'Button' import if you only use binding
// import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.ViewModelProvider;

import com.example.forher.R;
import com.example.forher.databinding.ActivityMainBinding;
import com.example.forher.utils.LocationHelper;
import com.example.forher.viewmodel.HomeViewModel;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private HomeViewModel viewModel;
    private static final int PERMISSION_REQUEST_CODE = 1;
    private LocationHelper locationHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        locationHelper = new LocationHelper(this);

        // Removed the duplicate btnProfile listener from here
        // It is correctly handled in setupClickListeners()

        setupNavigation();
        setupClickListeners();
        requestPermissions();
    }

    private void setupNavigation() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_launcher_foreground);
        }

        binding.navigationView.setNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            // Handle navigation
            item.setChecked(true);
            binding.drawerLayout.closeDrawers();
            return true;
        });
    }

    private void setupClickListeners() {
        // Emergency SOS button - call 112 and send SMS
        binding.sosButton.setOnClickListener(v -> triggerEmergencySOS());

        // Category buttons
        binding.btnPolice.setOnClickListener(v -> dialEmergency("100"));
        binding.btnFire.setOnClickListener(v -> dialEmergency("101"));
        binding.btnMedical.setOnClickListener(v -> dialEmergency("102"));
        binding.btnDisaster.setOnClickListener(v -> dialEmergency("108"));
        binding.btnWoman.setOnClickListener(v -> dialEmergency("1091"));
        binding.btnChild.setOnClickListener(v -> dialEmergency("1098"));
        binding.btnElderly.setOnClickListener(v -> dialEmergency("14567"));
        binding.btnRailway.setOnClickListener(v -> dialEmergency("139"));

        // Dial 112
        binding.btnDial112.setOnClickListener(v -> dialEmergency("112"));

        // Profile
        binding.btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));

        // FAQ
        binding.btnTopQuestions.setOnClickListener(v -> startActivity(new Intent(this, FAQActivity.class)));

        // Track Me
        binding.btnTrackMe.setOnClickListener(v -> showTrackMeLocation());

        // Police Near Me
        binding.btnNearestPolice.setOnClickListener(v -> findNearestPoliceStation());

        // Send SMS button
        binding.btnSend.setOnClickListener(v -> sendDescriptionToEmergencyContacts());
    }

    private void requestPermissions() {
        String[] permissions = {
                Manifest.permission.CALL_PHONE,
                Manifest.permission.SEND_SMS,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.READ_CONTACTS
        };

        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, permissions, PERMISSION_REQUEST_CODE);
                break;
            }
        }
    }

    private void triggerEmergencySOS() {
        // --- MODIFIED ---
        // Get emergency contact numbers from preferences
        SharedPreferences prefs = getSharedPreferences(ProfileActivity.SHARED_PREFS_NAME, Context.MODE_PRIVATE);
        String contact1 = prefs.getString(ProfileActivity.KEY_CONTACT_1, null);
        String contact2 = prefs.getString(ProfileActivity.KEY_CONTACT_2, null);

        // Check if at least one contact exists
        if ((contact1 == null || contact1.isEmpty()) && (contact2 == null || contact2.isEmpty())) {
            Toast.makeText(this, "Please add at least one emergency contact in Profile", Toast.LENGTH_LONG).show();
            return; // Stop if no contacts are set
        }

        // Send SMS with location
        locationHelper.getCurrentLocation(location -> {
            String locationLink = "No location found.";
            if (location != null) {
                double lat = location.getLatitude();
                double lng = location.getLongitude();
                locationLink = "http://maps.google.com/maps?q=" + lat + "," + lng;
            }

            String message = "I am in danger. My location: " + locationLink;

            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                    == PackageManager.PERMISSION_GRANTED) {

                SmsManager smsManager = SmsManager.getDefault();

                // Send SMS to Contact 1 if it exists
                if (contact1 != null && !contact1.isEmpty()) {
                    smsManager.sendTextMessage(contact1, null, message, null, null);
                }
                // Send SMS to Contact 2 if it exists
                if (contact2 != null && !contact2.isEmpty()) {
                    smsManager.sendTextMessage(contact2, null, message, null, null);
                }

                Toast.makeText(this, "SOS triggered! SMS sent to emergency contacts.", Toast.LENGTH_SHORT).show();

            } else {
                Toast.makeText(this, "SMS Permission not granted.", Toast.LENGTH_SHORT).show();
            }
        });

        // After sending SMS, try to CALL the first emergency contact
        if (contact1 != null && !contact1.isEmpty()) {
            dialEmergency(contact1);
        } else if (contact2 != null && !contact2.isEmpty()) {
            // If contact 1 doesn't exist, call contact 2 as a fallback
            dialEmergency(contact2);
        }
    }

    private void dialEmergency(String number) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + number));
            startActivity(intent);
        } else {
            Toast.makeText(this, "Call Permission not granted.", Toast.LENGTH_SHORT).show();
            // You might want to re-request permission here
        }
    }

    private void showTrackMeLocation() {
        locationHelper.getCurrentLocation(location -> {
            if (location != null) {
                double lat = location.getLatitude();
                double lng = location.getLongitude();
                String locationLink = "http://maps.google.com/maps?q=" + lat + "," + lng;

                // Show dialog to send location
                new AlertDialog.Builder(this)
                        .setTitle("Your Location")
                        .setMessage("Location: " + lat + ", " + lng + "\n\nSend this location to emergency contacts?")
                        .setPositiveButton("Send", (dialog, which) -> sendLocationToEmergencyContacts(locationLink))
                        .setNegativeButton("Cancel", null)
                        .show();
            } else {
                Toast.makeText(this, "Unable to get location", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendLocationToEmergencyContacts(String locationLink) {
        // --- MODIFIED ---
        SharedPreferences prefs = getSharedPreferences(ProfileActivity.SHARED_PREFS_NAME, Context.MODE_PRIVATE);
        String contact1 = prefs.getString(ProfileActivity.KEY_CONTACT_1, null);
        String contact2 = prefs.getString(ProfileActivity.KEY_CONTACT_2, null);

        if ((contact1 == null || contact1.isEmpty()) && (contact2 == null || contact2.isEmpty())) {
            Toast.makeText(this, "Please add at least one emergency contact in Profile", Toast.LENGTH_LONG).show();
            return;
        }

        String message = "My current location: " + locationLink;

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED) {

            SmsManager smsManager = SmsManager.getDefault();

            // Send SMS to Contact 1 if it exists
            if (contact1 != null && !contact1.isEmpty()) {
                smsManager.sendTextMessage(contact1, null, message, null, null);
            }
            // Send SMS to Contact 2 if it exists
            if (contact2 != null && !contact2.isEmpty()) {
                smsManager.sendTextMessage(contact2, null, message, null, null);
            }

            Toast.makeText(this, "Location sent to emergency contacts", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "SMS Permission not granted.", Toast.LENGTH_SHORT).show();
        }
    }

    private void findNearestPoliceStation() {
        locationHelper.getCurrentLocation(location -> {
            if (location != null) {
                // In a real implementation, this would call Google Places API
                // For now, open Google Maps with a search for police stations
                Uri gmmIntentUri = Uri.parse("geo:" + location.getLatitude() + "," + location.getLongitude() + "?q=police station");
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");

                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                } else {
                    Toast.makeText(this, "Google Maps not installed.", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Please enable location services", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendDescriptionToEmergencyContacts() {
        String description = binding.editTextDescription.getText().toString().trim();

        if (description.isEmpty()) {
            Toast.makeText(this, "Please describe the situation", Toast.LENGTH_SHORT).show();
            return;
        }

        locationHelper.getCurrentLocation(location -> {
            // --- MODIFIED ---
            SharedPreferences prefs = getSharedPreferences(ProfileActivity.SHARED_PREFS_NAME, Context.MODE_PRIVATE);
            String contact1 = prefs.getString(ProfileActivity.KEY_CONTACT_1, null);
            String contact2 = prefs.getString(ProfileActivity.KEY_CONTACT_2, null);

            if ((contact1 == null || contact1.isEmpty()) && (contact2 == null || contact2.isEmpty())) {
                Toast.makeText(this, "Please add at least one emergency contact in Profile", Toast.LENGTH_LONG).show();
                return;
            }

            String locationText = "";
            if (location != null) {
                double lat = location.getLatitude();
                double lng = location.getLongitude();
                String locationLink = "http://maps.google.com/maps?q=" + lat + "," + lng;
                locationText = "\n\nMy location: " + locationLink;
            }

            String message = description + locationText;

            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                    == PackageManager.PERMISSION_GRANTED) {

                SmsManager smsManager = SmsManager.getDefault();

                // Send SMS to Contact 1 if it exists
                if (contact1 != null && !contact1.isEmpty()) {
                    smsManager.sendTextMessage(contact1, null, message, null, null);
                }
                // Send SMS to Contact 2 if it exists
                if (contact2 != null && !contact2.isEmpty()) {
                    smsManager.sendTextMessage(contact2, null, message, null, null);
                }

                Toast.makeText(this, "SMS sent to emergency contacts", Toast.LENGTH_SHORT).show();
                binding.editTextDescription.setText("");
            } else {
                Toast.makeText(this, "SMS Permission not granted.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == android.R.id.home) {
            binding.drawerLayout.openDrawer(binding.navigationView);
            return true;
        }
        // Handle other menu items if you have them
        return super.onOptionsItemSelected(item);
    }

    // --- IMPORTANT NOTE ---
    /*
    Regarding your request: "if that person does not pick, it must call the second emergency number."

    This feature (detecting if a call was answered) is EXTREMELY complex in modern Android.
    It requires a background service (BroadcastReceiver) to monitor the phone's call state
    (TelephonyManager.EXTRA_STATE_RINGING, EXTRA_STATE_OFFHOOK, EXTRA_STATE_IDLE).

    The code I have provided is a simpler, more reliable approach:
    1. It sends an SMS to BOTH contacts immediately (this is most important).
    2. It attempts to CALL the FIRST contact.

    If you want to implement the "call chaining," it is a major feature that requires
    new classes, not just a modification to MainActivity. I recommend getting this
    current version working perfectly first.
    */
}