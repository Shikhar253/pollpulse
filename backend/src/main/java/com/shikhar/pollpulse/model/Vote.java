package com.shikhar.pollpulse.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

/**
 * Records which voter (identified by a client-generated fingerprint stored
 * in the browser) has already voted on a poll, so a refresh or resubmission
 * can't double-count a vote.
 */
@Entity
@Table(name = "votes", uniqueConstraints = @UniqueConstraint(columnNames = {"poll_id", "voterFingerprint"}))
@Getter
@Setter
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "poll_id", nullable = false)
    private UUID pollId;

    @Column(nullable = false)
    private String voterFingerprint;

    @Column(nullable = false)
    private UUID optionId;
}
