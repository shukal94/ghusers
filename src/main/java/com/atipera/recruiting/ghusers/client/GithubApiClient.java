package com.atipera.recruiting.ghusers.client;

import com.atipera.recruiting.ghusers.client.dto.github.GithubRepoResponse;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubBranchDto;

import java.util.List;

public interface GithubApiClient {
    GithubRepoResponse getRepositoriesOwnedByUser(String username);
    List<GithubBranchDto> getBranchesForRepository(String username, String repositoryName);
}
