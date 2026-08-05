package com.shikhar.pollpulse.controller;

import com.shikhar.pollpulse.dto.CreatePollRequest;
import com.shikhar.pollpulse.dto.PollResponse;
import com.shikhar.pollpulse.dto.VoteRequest;
import com.shikhar.pollpulse.model.Poll;
import com.shikhar.pollpulse.service.PollService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/polls")
@RequiredArgsConstructor
public class PollController {

    private final PollService pollService;

    @PostMapping
    public ResponseEntity<PollResponse> create(@Valid @RequestBody CreatePollRequest request) {
        Poll poll = pollService.createPoll(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new PollResponse(poll));
    }

    @GetMapping("/{id}")
    public PollResponse getById(@PathVariable UUID id) {
        return new PollResponse(pollService.getById(id));
    }

    @GetMapping("/join/{code}")
    public PollResponse getByJoinCode(@PathVariable String code) {
        return new PollResponse(pollService.getByJoinCode(code));
    }

    @PostMapping("/{id}/vote")
    public PollResponse vote(@PathVariable UUID id, @Valid @RequestBody VoteRequest request) {
        return new PollResponse(pollService.vote(id, request));
    }

    @PostMapping("/{id}/close")
    public PollResponse close(@PathVariable UUID id) {
        return new PollResponse(pollService.close(id));
    }
}
