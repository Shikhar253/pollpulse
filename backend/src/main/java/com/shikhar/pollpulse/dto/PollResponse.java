package com.shikhar.pollpulse.dto;

import com.shikhar.pollpulse.model.Poll;
import com.shikhar.pollpulse.model.PollOption;
import lombok.Getter;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
public class PollResponse {
    private final UUID id;
    private final String joinCode;
    private final String question;
    private final boolean closed;
    private final List<OptionResponse> options;

    public PollResponse(Poll poll) {
        this.id = poll.getId();
        this.joinCode = poll.getJoinCode();
        this.question = poll.getQuestion();
        this.closed = poll.isClosed();
        this.options = poll.getOptions().stream().map(OptionResponse::new).collect(Collectors.toList());
    }

    @Getter
    public static class OptionResponse {
        private final UUID id;
        private final String text;
        private final long voteCount;

        public OptionResponse(PollOption option) {
            this.id = option.getId();
            this.text = option.getText();
            this.voteCount = option.getVoteCount();
        }
    }
}
