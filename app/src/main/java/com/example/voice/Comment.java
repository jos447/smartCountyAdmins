package com.example.voice;
public class Comment {
    public String id;
    public String userName;
    public String text;
    public long createdAt;

    public Comment() {}
    public Comment(String id, String userName, String text, long createdAt) {
        this.id = id;
        this.userName = userName;
        this.text = text;
        this.createdAt = createdAt;
    }
}
