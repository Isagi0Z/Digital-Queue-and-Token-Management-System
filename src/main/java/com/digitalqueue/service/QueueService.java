package com.digitalqueue.service;

import com.digitalqueue.model.QueueEntity;
import com.digitalqueue.repository.QueueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QueueService {

    @Autowired
    private QueueRepository queueRepository;

    // Create or update queue
    public QueueEntity saveQueue(QueueEntity queue) {
        return queueRepository.save(queue);
    }

    // Fetch all queues
    public List<QueueEntity> getAllQueues() {
        return queueRepository.findAll();
    }

    // Find queue by name
    public QueueEntity getQueueByName(String name) {
        return queueRepository.findByName(name);
    }

    // Delete queue by ID
    public void deleteQueue(Long id) {
        queueRepository.deleteById(id);
    }
}
