package com.example.chatapp;

public class Message {
    String text;
    String time;
    Boolean isSent;



    public Message(String text, String time, Boolean isSent) {
        this.text = text;
        this.time = time;
        this.isSent = isSent;

    }
    public String getText() {
        return text;
    }

    public String getTime() { return time; }

    public Boolean getIsSent() { return isSent; }

}
