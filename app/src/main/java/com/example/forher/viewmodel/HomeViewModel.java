package com.example.forher.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

public class HomeViewModel extends AndroidViewModel {
    public MutableLiveData<String> currentLocation = new MutableLiveData<>();
    public MutableLiveData<Integer> batteryLevel = new MutableLiveData<>();
    
    public HomeViewModel(Application application) {
        super(application);
    }
}


