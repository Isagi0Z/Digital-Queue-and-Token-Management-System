package com.digitalqueue.model;

public class Token {
    private Long id;
    private Long queueId;
    private Long userId;
    private Long counterId;
    private int tokenNumber;
    private String status; // WAITING, SERVED, SKIPPED
    private int estimatedWaitTime; // in minutes

    // Constructor
    public Token(Long id, Long queueId, Long userId, Long counterId, int tokenNumber, String status) {
        this.id = id;
        this.queueId = queueId;
        this.userId = userId;
        this.counterId = counterId;
        this.tokenNumber = tokenNumber;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getQueueId() { return queueId; }
    public void setQueueId(Long queueId) { this.queueId = queueId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCounterId() { return counterId; }
    public void setCounterId(Long counterId) { this.counterId = counterId; }

    public int getTokenNumber() { return tokenNumber; }
    public void setTokenNumber(int tokenNumber) { this.tokenNumber = tokenNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getEstimatedWaitTime() { return estimatedWaitTime; }
    public void setEstimatedWaitTime(int estimatedWaitTime) { this.estimatedWaitTime = estimatedWaitTime; }

    // AI-inspired waiting time prediction
    public void predictWaitTime(int avgServiceTime, int tokensAhead) throws InvalidPredictionException {
        if (avgServiceTime < 0 || tokensAhead < 0) {
            throw new InvalidPredictionException("Invalid values for waiting time prediction!");
        }
        this.estimatedWaitTime = avgServiceTime * tokensAhead;
    }

    @Override
    public String toString() {
        return "Token [#" + tokenNumber + ", Queue=" + queueId + ", Counter=" + counterId +
               ", Status=" + status + ", EstWait=" + estimatedWaitTime + " mins]";
    }
}
