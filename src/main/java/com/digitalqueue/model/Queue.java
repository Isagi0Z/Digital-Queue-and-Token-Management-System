package com.digitalqueue.model;

import java.util.ArrayList;
import java.util.List;

public class Queue {
    private Long id;
    private String name;
    private String location;
    private String status; // ACTIVE, INACTIVE
    private List<Token> tokens; // Composition – Queue "has many" Tokens

    // Constructor
    public Queue(Long id, String name, String location, String status) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.status = status;
        this.tokens = new ArrayList<>();
    }

    // Encapsulation – getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Token> getTokens() {
        return tokens;
    }

    // Add new token to queue
    public void addToken(Token token) {
        tokens.add(token);
    }

    // Display queue info
    @Override
    public String toString() {
        return "Queue [ID=" + id + ", Name=" + name + ", Location=" + location +
                ", Status=" + status + ", Tokens=" + tokens.size() + "]";
    }
}
