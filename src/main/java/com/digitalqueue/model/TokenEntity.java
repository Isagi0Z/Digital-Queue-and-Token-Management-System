package com.digitalqueue.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // ✅ add this
import com.digitalqueue.exception.InvalidPredictionException;

@Entity
@Table(name = "tokens")
public class TokenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int tokenNumber;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private int estimatedWaitTime = 0;

    // ---------- RELATIONSHIPS ----------
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "queue_id", nullable = false)
    @JsonIgnoreProperties("tokens") // ✅ prevents including token list again
    private QueueEntity queue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private User user;

    // ---------- CONSTRUCTORS ----------
    public TokenEntity() {}

    public TokenEntity(int tokenNumber, String status) {
        this.tokenNumber = tokenNumber;
        this.status = status;
        this.estimatedWaitTime = 0;
    }

    // ---------- GETTERS & SETTERS ----------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getTokenNumber() { return tokenNumber; }
    public void setTokenNumber(int tokenNumber) { this.tokenNumber = tokenNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getEstimatedWaitTime() { return estimatedWaitTime; }
    public void setEstimatedWaitTime(int estimatedWaitTime) { this.estimatedWaitTime = estimatedWaitTime; }

    public QueueEntity getQueue() { return queue; }
    public void setQueue(QueueEntity queue) { this.queue = queue; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public void predictWaitTime(int avgServiceTime, int tokensAhead) throws InvalidPredictionException {
        if (avgServiceTime < 0 || tokensAhead < 0) {
            throw new InvalidPredictionException("Invalid prediction input values!");
        }
        this.estimatedWaitTime = avgServiceTime * tokensAhead;
    }

    @Override
    public String toString() {
        return "TokenEntity [#" + tokenNumber +
                ", Status=" + status +
                ", EstWait=" + estimatedWaitTime + " mins]";
    }
}
