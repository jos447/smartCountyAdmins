package com.example.voice;

public class Post1 {
    private String id;
    private String text;      // maps to Firebase "text"
    private String location;  // maps to Firebase "location"
    private String status;    // "approved", "working on", "started"
    private String imageUrl;  // Base64 image (optional)
    private long timestamp;   // optional: for tracking dates

    public Post1() {} // Required for Firebase

    public Post1(String id, String text, String location, String status, String imageUrl, long timestamp) {
        this.id = id;
        this.text = text;
        this.location = location;
        this.status = status;
        this.imageUrl = imageUrl;
        this.timestamp = timestamp;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
/*package com.example.voice;

import java.util.HashMap;
import java.util.Map;

public class Post1 {
    private String id;
    private String text;      // maps to Firebase "text"
    private String location;  // maps to Firebase "location"
    private String status;    // "approved", "working on", "started"
    private String imageUrl;  // Base64 image (optional)
    private long timestamp;   // optional: for tracking dates
    private int likeCount;    // number of likes
    private Map<String, Boolean> likedBy; // userId -> true

    public Post1() {
        this.likeCount = 0;
        this.likedBy = new HashMap<>();
    }

    public Post1(String id, String text, String location, String status, String imageUrl, long timestamp) {
        this.id = id;
        this.text = text;
        this.location = location;
        this.status = status;
        this.imageUrl = imageUrl;
        this.timestamp = timestamp;
        this.likeCount = 0;
        this.likedBy = new HashMap<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getLikeCount() { return likeCount; }
    public void setLikeCount(int likeCount) { this.likeCount = likeCount; }

    public Map<String, Boolean> getLikedBy() { return likedBy; }
    public void setLikedBy(Map<String, Boolean> likedBy) { this.likedBy = likedBy; }
}*/
