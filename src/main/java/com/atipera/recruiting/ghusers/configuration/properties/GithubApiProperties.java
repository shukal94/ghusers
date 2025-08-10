package com.atipera.recruiting.ghusers.configuration.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.github")
public record GithubApiProperties(
    String baseUrl,
    String token,
    String accept
) {}
