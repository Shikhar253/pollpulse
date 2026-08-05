package com.shikhar.pollpulse.service;

import com.shikhar.pollpulse.dto.CreatePollRequest;
import com.shikhar.pollpulse.dto.PollResponse;
import com.shikhar.pollpulse.dto.VoteRequest;
import com.shikhar.pollpulse.model.Poll;
import com.shikhar.pollpulse.model.PollOption;
import com.shikhar.pollpulse.model.Vote;
import com.shikhar.pollpulse.repository.PollOptionRepository;
import com.shikhar.pollpulse.repository.PollRepository;
import com.shikhar.pollpulse.repository.VoteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PollService {

    private static final String CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"; // no O/0/I/1 ambiguity
    private static final SecureRandom RANDOM = new SecureRandom();

    private final PollRepository pollRepository;
    private final PollOptionRepository pollOptionRepository;
    private final VoteRepository voteRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Transactional
    public Poll createPoll(CreatePollRequest request) {
        Poll poll = new Poll();
        poll.setQuestion(request.getQuestion());
        poll.setJoinCode(generateUniqueJoinCode());

        for (String text : request.getOptions()) {
            PollOption option = new PollOption();
            option.setText(text);
            option.setPoll(poll);
            poll.getOptions().add(option);
        }

        return pollRepository.save(poll);
    }

    public Poll getByJoinCode(String joinCode) {
        return pollRepository.findByJoinCode(joinCode.toUpperCase())
                .orElseThrow(() -> new NoSuchElementException("No poll found for code " + joinCode));
    }

    public Poll getById(UUID id) {
        return pollRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Poll not found"));
    }

    /**
     * Casts a vote and broadcasts the updated tallies to every connected
     * client over WebSocket. A unique constraint on (poll_id, voterFingerprint)
     * makes double-voting a 409, not a silently-ignored no-op.
     */
    @Transactional
    public Poll vote(UUID pollId, VoteRequest request) {
        Poll poll = getById(pollId);

        if (poll.isClosed()) {
            throw new IllegalStateException("This poll is closed");
        }

        voteRepository.findByPollIdAndVoterFingerprint(pollId, request.getVoterFingerprint())
                .ifPresent(v -> { throw new IllegalStateException("You have already voted on this poll"); });

        PollOption option = poll.getOptions().stream()
                .filter(o -> o.getId().equals(request.getOptionId()))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Option not found on this poll"));

        option.setVoteCount(option.getVoteCount() + 1);
        pollOptionRepository.save(option);

        Vote vote = new Vote();
        vote.setPollId(pollId);
        vote.setVoterFingerprint(request.getVoterFingerprint());
        vote.setOptionId(option.getId());
        voteRepository.save(vote);

        PollResponse updated = new PollResponse(poll);
        messagingTemplate.convertAndSend("/topic/polls/" + pollId, updated);

        return poll;
    }

    @Transactional
    public Poll close(UUID pollId) {
        Poll poll = getById(pollId);
        poll.setClosed(true);
        Poll saved = pollRepository.save(poll);
        messagingTemplate.convertAndSend("/topic/polls/" + pollId, new PollResponse(saved));
        return saved;
    }

    private String generateUniqueJoinCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder(5);
            for (int i = 0; i < 5; i++) {
                sb.append(CODE_CHARS.charAt(RANDOM.nextInt(CODE_CHARS.length())));
            }
            code = sb.toString();
        } while (pollRepository.findByJoinCode(code).isPresent());
        return code;
    }
}
