package com.shikhar.pollpulse.repository;

import com.shikhar.pollpulse.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VoteRepository extends JpaRepository<Vote, UUID> {
    Optional<Vote> findByPollIdAndVoterFingerprint(UUID pollId, String voterFingerprint);
}
