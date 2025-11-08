package com.example.forher.ui;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forher.R; // Make sure this import is correct

public class ProfileActivity extends AppCompatActivity {

    // Define keys for SharedPreferences (best practice)
    public static final String SHARED_PREFS_NAME = "MyProfilePrefs";
    public static final String KEY_NAME = "userName";
    public static final String KEY_ADDRESS = "userAddress";
    public static final String KEY_PHONE = "userPhone";
    public static final String KEY_AGE = "userAge";
    public static final String KEY_CONTACT_1 = "emergencyContact1";
    public static final String KEY_CONTACT_2 = "emergencyContact2";

    // UI Elements
    private EditText etName, etAddress, etPhone, etAge, etContact1, etContact2;
    private Button btnSave;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(SHARED_PREFS_NAME, Context.MODE_PRIVATE);

        // Find all UI elements by their IDs from the XML
        etName = findViewById(R.id.editTextName);
        etAddress = findViewById(R.id.editTextAddress);
        etPhone = findViewById(R.id.editTextPhone);
        etAge = findViewById(R.id.editTextAge);
        etContact1 = findViewById(R.id.editTextContact1);
        etContact2 = findViewById(R.id.editTextContact2);
        btnSave = findViewById(R.id.buttonSave);

        // Load any saved data into the fields
        loadData();

        // Set click listener for the Save button
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });
    }

    /**
     * Loads data from SharedPreferences and populates the EditText fields.
     */
    private void loadData() {
        // Get data, providing a default value "" if the key doesn't exist
        etName.setText(sharedPreferences.getString(KEY_NAME, ""));
        etAddress.setText(sharedPreferences.getString(KEY_ADDRESS, ""));
        etPhone.setText(sharedPreferences.getString(KEY_PHONE, ""));
        etAge.setText(sharedPreferences.getString(KEY_AGE, ""));
        etContact1.setText(sharedPreferences.getString(KEY_CONTACT_1, ""));
        etContact2.setText(sharedPreferences.getString(KEY_CONTACT_2, ""));
    }

    /**
     * Saves the data from the EditText fields into SharedPreferences.
     */
    private void saveData() {
        // Get an editor to write to SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Put the data from each EditText into the editor
        editor.putString(KEY_NAME, etName.getText().toString().trim());
        editor.putString(KEY_ADDRESS, etAddress.getText().toString().trim());
        editor.putString(KEY_PHONE, etPhone.getText().toString().trim());
        editor.putString(KEY_AGE, etAge.getText().toString().trim());
        editor.putString(KEY_CONTACT_1, etContact1.getText().toString().trim());
        editor.putString(KEY_CONTACT_2, etContact2.getText().toString().trim());

        // Apply the changes
        editor.apply();

        // Show a confirmation message to the user
        Toast.makeText(this, "Details Saved Successfully!", Toast.LENGTH_SHORT).show();

        // Optional: close the activity and go back to the previous screen
        // finish();
    }
}