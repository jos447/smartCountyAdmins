package com.example.voice;
public class Vote {
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGenderPosition() {
        return genderPosition;
    }

    public void setGenderPosition(String genderPosition) {
        this.genderPosition = genderPosition;
    }

    String id ;
    String dob;
    String genderPosition ;

    public Vote() {
    }

    public Vote(String name, String id, String dob, String genderPosition) {
        this.name = name;
        this.id = id;
        this.dob = dob;
        this.genderPosition = genderPosition;
    }
}
