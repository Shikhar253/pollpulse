package com.shikhar.pollpulse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class VoteRequest {

    @NotNull
    private UUID optionId;

    /** Client-generated fingerprint (e.g. a UUID stashed in localStorage) - not PII. */
    @NotBlank
    private String voterFingerprint;
}
