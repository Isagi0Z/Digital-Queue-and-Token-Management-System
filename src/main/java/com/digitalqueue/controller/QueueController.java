package com.digitalqueue.controller;

import com.digitalqueue.model.QueueEntity;
import com.digitalqueue.model.TokenEntity;
import com.digitalqueue.repository.QueueRepository;
import com.digitalqueue.repository.TokenRepository;
import com.digitalqueue.service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/queues")
public class QueueController {

    @Autowired
    private QueueService queueService;

    @Autowired
    private QueueRepository queueRepository;

    @Autowired
    private TokenRepository tokenRepository;

    // ✅ Add new queue
    @PostMapping("/add")
    public QueueEntity addQueue(@RequestBody QueueEntity queue) {
        return queueService.saveQueue(queue);
    }

    // ✅ Get all queues
    @GetMapping
    public List<QueueEntity> getAllQueues() {
        return queueService.getAllQueues();
    }

    // ✅ Get queue by name
    @GetMapping("/{name}")
    public QueueEntity getQueueByName(@PathVariable String name) {
        return queueService.getQueueByName(name);
    }

    // ✅ Delete queue by ID
    @DeleteMapping("/{id}")
    public String deleteQueue(@PathVariable Long id) {
        queueService.deleteQueue(id);
        return "Queue with ID " + id + " deleted successfully.";
    }

    // ✅ NEW: Get all tokens for a given queue ID
    @GetMapping("/{id}/tokens")
    public ResponseEntity<?> getTokensByQueue(@PathVariable Long id) {
        try {
            QueueEntity queue = queueRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Queue not found"));
            List<TokenEntity> tokens = tokenRepository.findByQueue(queue);
            return ResponseEntity.ok(tokens);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error fetching tokens: " + e.getMessage());
        }
    }
}
