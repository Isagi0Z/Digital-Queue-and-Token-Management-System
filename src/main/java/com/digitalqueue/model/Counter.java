package com.digitalqueue.model;

public class Counter extends Queue {
    private Long counterId;
    private String counterName;
    private Token currentToken; // The token currently being served

    // Constructor — notice it calls the superclass constructor (Inheritance)
    public Counter(Long queueId, String queueName, String location, String status,
                   Long counterId, String counterName) {
        super(queueId, queueName, location, status);
        this.counterId = counterId;
        this.counterName = counterName;
    }

    // Getters and setters
    public Long getCounterId() { return counterId; }
    public void setCounterId(Long counterId) { this.counterId = counterId; }

    public String getCounterName() { return counterName; }
    public void setCounterName(String counterName) { this.counterName = counterName; }

    public Token getCurrentToken() { return currentToken; }
    public void setCurrentToken(Token currentToken) { this.currentToken = currentToken; }

    // Method to mark token as served
    public void completeToken() {
        if (currentToken != null) {
            currentToken.setStatus("SERVED");
            System.out.println("✅ Token " + currentToken.getTokenNumber() + " served at " + counterName);
            currentToken = null;
        } else {
            System.out.println("⚠️ No active token at this counter.");
        }
    }

    @Override
    public String toString() {
        return "Counter [CounterID=" + counterId + ", Name=" + counterName +
               ", CurrentToken=" + (currentToken != null ? currentToken.getTokenNumber() : "None") + "]";
    }
}
