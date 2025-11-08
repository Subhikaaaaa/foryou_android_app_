package com.example.forher.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "chat_messages")
public class ChatMessage {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public String senderId;
    public String message;
    public String messageType; // TEXT, VOICE, IMAGE
    public String timestamp;
    public boolean isFromUser;
    public String mediaUri;
    
    public ChatMessage() {
        this.messageType = "TEXT";
        this.timestamp = String.valueOf(System.currentTimeMillis());
    }
}


