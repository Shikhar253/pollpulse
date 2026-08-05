package com.shikhar.pollpulse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreatePollRequest {

    @NotBlank
    private String question;

    @Size(min = 2, max = 8, message = "Poll must have between 2 and 8 options")
    private List<@NotBlank String> options;
}
