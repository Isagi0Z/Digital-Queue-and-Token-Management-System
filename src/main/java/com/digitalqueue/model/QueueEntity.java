package com.digitalqueue.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // ✅ add this
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "queues")
public class QueueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String location;

    @Column(nullable = false)
    private String status; // ACTIVE / INACTIVE

    // ✅ Relationship: One Queue has many Tokens
    @OneToMany(mappedBy = "queue", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore // ⛔ prevents infinite recursion when serializing
    private List<TokenEntity> tokens = new ArrayList<>();

    // ---------- CONSTRUCTORS ----------
    public QueueEntity() {}

    public QueueEntity(String name, String location, String status) {
        this.name = name;
        this.location = location;
        this.status = status;
    }

    // ---------- GETTERS & SETTERS ----------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<TokenEntity> getTokens() { return tokens; }
    public void setTokens(List<TokenEntity> tokens) { this.tokens = tokens; }

    // ---------- RELATIONSHIP HELPERS ----------
    public void addToken(TokenEntity token) {
        if (tokens == null) tokens = new ArrayList<>();
        tokens.add(token);
        token.setQueue(this);
    }

    public void removeToken(TokenEntity token) {
        if (tokens != null) {
            tokens.remove(token);
            token.setQueue(null);
        }
    }

    @Override
    public String toString() {
        return "QueueEntity [ID=" + id +
                ", Name=" + name +
                ", Location=" + location +
                ", Status=" + status +
                ", Tokens=" + (tokens != null ? tokens.size() : 0) + "]";
    }
}
