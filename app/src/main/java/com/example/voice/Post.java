package com.example.voice;
public class Post {
    private String id;
    private String message;
    private String image;
    private int likeCount;

    public Post() {
        // Required empty constructor for Firebase
    }

    public Post(String message, String image) {
        this.message = message;
        this.image = image;
        this.likeCount = 0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }
}
