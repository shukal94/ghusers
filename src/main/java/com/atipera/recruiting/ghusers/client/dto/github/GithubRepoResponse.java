package com.atipera.recruiting.ghusers.client.dto.github;

import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubNotFoundDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubRepoDto;

import java.util.List;

public sealed interface GithubRepoResponse {
    record ReposList(List<GithubRepoDto> items) implements GithubRepoResponse {}
    record NotFound(GithubNotFoundDto notFound) implements GithubRepoResponse {}
}
