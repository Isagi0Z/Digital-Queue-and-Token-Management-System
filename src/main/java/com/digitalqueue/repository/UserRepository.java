package com.digitalqueue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.digitalqueue.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom finder method example
    User findByEmail(String email);
}
