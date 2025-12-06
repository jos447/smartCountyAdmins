package com.example.voice;
public class Bizz {
    String name;
    String owner;
    String number;
    String kra;
    String location;
    String employee;
    String type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getKra() {
        return kra;
    }

    public void setKra(String kra) {
        this.kra = kra;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEmployee() {
        return employee;
    }

    public void setEmployee(String employee) {
        this.employee = employee;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Bizz() {
    }

    public Bizz(String name, String owner, String number, String kra, String location, String employee, String type) {
        this.name = name;
        this.owner = owner;
        this.number = number;
        this.kra = kra;
        this.location = location;
        this.employee = employee;
        this.type = type;
    }
}

