package com.shikhar.pollpulse.repository;

import com.shikhar.pollpulse.model.Poll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PollRepository extends JpaRepository<Poll, UUID> {
    Optional<Poll> findByJoinCode(String joinCode);
}
