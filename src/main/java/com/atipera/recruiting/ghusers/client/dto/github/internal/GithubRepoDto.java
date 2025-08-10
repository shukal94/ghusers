package com.atipera.recruiting.ghusers.client.dto.github.internal;

public record GithubRepoDto(String name, Boolean fork, GithubRepoOwnerDto owner) {
}
