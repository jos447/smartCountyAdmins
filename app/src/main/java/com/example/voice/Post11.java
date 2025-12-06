package com.example.voice;



public class Post11 {
    public String id;
    public String userName;
    public String content;
    public int commentCount;
    public String imageBase64;
    public int likes;
    public long createdAt;

    public Post11() {}

    public Post11(String id, int commentCount, String userName, String content, String imageBase64, int likes, long createdAt) {
        this.id = id;
        this.commentCount = commentCount;
        this.userName = userName;
        this.content = content;
        this.imageBase64 = imageBase64;
        this.likes = likes;
        this.createdAt = createdAt;
    }
}
