package com.digitalqueue.controller;

import com.digitalqueue.model.TokenEntity;
import com.digitalqueue.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // ✅ Allow access from frontend (React / HTML)
public class TokenController {

    @Autowired
    private TokenService tokenService;

    // ✅ Generate a new token for a queue
    @PostMapping("/tokens/generate")
    public ResponseEntity<TokenEntity> generateToken(@RequestParam Long queueId, @RequestParam int tokenNumber) {
        TokenEntity token = tokenService.generateToken(queueId, tokenNumber);
        if (token == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(token);
    }

    // ✅ Get all tokens for a queue (used by frontend "View Tokens" button)
    @GetMapping("/queues/{queueId}/tokens")
    public ResponseEntity<List<TokenEntity>> getTokensByQueue(@PathVariable Long queueId) {
        List<TokenEntity> tokens = tokenService.getTokensByQueue(queueId);
        return ResponseEntity.ok(tokens);
    }

    // ✅ Mark token as served
    @PutMapping("/tokens/{tokenId}/serve")
    public ResponseEntity<String> markTokenAsServed(@PathVariable Long tokenId) {
        tokenService.markTokenAsServed(tokenId);
        return ResponseEntity.ok("✅ Token marked as served successfully!");
    }
}
