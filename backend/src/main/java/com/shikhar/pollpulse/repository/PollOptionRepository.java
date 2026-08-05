package com.shikhar.pollpulse.repository;

import com.shikhar.pollpulse.model.PollOption;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PollOptionRepository extends JpaRepository<PollOption, UUID> {
}
