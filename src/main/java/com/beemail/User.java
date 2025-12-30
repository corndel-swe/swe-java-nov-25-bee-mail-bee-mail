package com.beemail;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String id;
    private final String username;
    private final List<Message> inbox = new ArrayList<>();
    private App app;

    public User(String id, String username) {
        this.id = id;
        this.username = username;
    }

    public void addUser(App app) {
        app.addUser(this);
    }


    public void sendMessage(App app){
        App.sendMessage(this);
    }


//Getters
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public List<Message> getInbox() {
        return inbox;
    }

    public App getApp() {
        return app;
    }

    // Setter
    public void setApp(App app) {
        this.app = app;
    }


}
