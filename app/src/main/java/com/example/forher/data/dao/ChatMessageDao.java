package com.example.forher.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.forher.data.entity.ChatMessage;

import java.util.List;

@Dao
public interface ChatMessageDao {
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    LiveData<List<ChatMessage>> getAllMessages();
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertMessage(ChatMessage message);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMessages(List<ChatMessage> messages);
    
    @Query("DELETE FROM chat_messages")
    void deleteAllMessages();
}


