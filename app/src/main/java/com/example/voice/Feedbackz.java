package com.example.voice;

public class Feedbackz {
    String topic;
    String issue;

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public Feedbackz() {
    }

    public Feedbackz(String topic, String issue) {
        this.topic = topic;
        this.issue = issue;
    }
}
