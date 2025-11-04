package com.digitalqueue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.digitalqueue.model.TokenEntity;
import com.digitalqueue.model.QueueEntity;

import java.util.List;

@Repository
public interface TokenRepository extends JpaRepository<TokenEntity, Long> {

    // ✅ Fetch all tokens that belong to a specific queue
    List<TokenEntity> findByQueue(QueueEntity queue);

    // ✅ Optional: Fetch tokens by status (WAITING, SERVED, SKIPPED)
    List<TokenEntity> findByStatus(String status);

    // ✅ Optional: Fetch all tokens for a queue by specific status
    List<TokenEntity> findByQueueAndStatus(QueueEntity queue, String status);
}
