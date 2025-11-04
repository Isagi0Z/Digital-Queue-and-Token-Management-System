package com.digitalqueue.service;

import com.digitalqueue.model.QueueEntity;
import com.digitalqueue.model.TokenEntity;
import com.digitalqueue.repository.QueueRepository;
import com.digitalqueue.repository.TokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TokenService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private QueueRepository queueRepository;

    // ✅ Generate a new token for a queue
    public TokenEntity generateToken(Long queueId, int tokenNumber) {
        Optional<QueueEntity> queueOpt = queueRepository.findById(queueId);
        if (queueOpt.isEmpty()) return null;

        QueueEntity queue = queueOpt.get();

        // Create new token
        TokenEntity token = new TokenEntity(tokenNumber, "WAITING");
        token.setQueue(queue);

        // Simulated AI Wait Time (avg 5 mins per token)
        int avgServiceTime = 5;
        int tokensAhead = queue.getTokens().size();
        token.setEstimatedWaitTime(avgServiceTime * tokensAhead);

        // Add token to queue and persist
        queue.addToken(token);
        queueRepository.save(queue); // cascade saves token

        return tokenRepository.save(token);
    }

    // ✅ Get all tokens for a specific queue (used in "View Tokens")
    public List<TokenEntity> getTokensByQueue(Long queueId) {
        Optional<QueueEntity> queueOpt = queueRepository.findById(queueId);
        if (queueOpt.isEmpty()) return List.of();

        QueueEntity queue = queueOpt.get();
        return tokenRepository.findByQueue(queue);
    }

    // ✅ Mark a token as served (used in "Mark Served")
    public void markTokenAsServed(Long tokenId) {
        Optional<TokenEntity> tokenOpt = tokenRepository.findById(tokenId);
        if (tokenOpt.isPresent()) {
            TokenEntity token = tokenOpt.get();
            token.setStatus("SERVED");
            tokenRepository.save(token);
        }
    }
}
