package com.atipera.recruiting.ghusers.client.dto.github.internal;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GithubNotFoundDto(
    String message,
    @JsonProperty("documentation_url") String documentationUrl,
    String status
) {}
