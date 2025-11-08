package com.example.forher.data.repository;

import android.app.Application;

import com.example.forher.data.AppDatabase;
import com.example.forher.data.dao.UserDao;
import com.example.forher.data.entity.User;

public class UserRepository {
    private UserDao userDao;
    
    public UserRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        userDao = database.userDao();
    }
    
    public long insertUser(User user) {
        return userDao.insertUser(user);
    }
    
    public void updateUser(User user) {
        userDao.updateUser(user);
    }
}


