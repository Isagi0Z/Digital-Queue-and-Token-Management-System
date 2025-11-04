package com.digitalqueue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.digitalqueue.model.QueueEntity;

@Repository
public interface QueueRepository extends JpaRepository<QueueEntity, Long> {
    QueueEntity findByName(String name);
}
