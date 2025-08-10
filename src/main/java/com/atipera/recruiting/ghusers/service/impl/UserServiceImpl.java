package com.atipera.recruiting.ghusers.service.impl;

import com.atipera.recruiting.ghusers.client.dto.github.GithubRepoResponse;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubBranchDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubNotFoundDto;
import com.atipera.recruiting.ghusers.dto.BranchInfoDto;
import com.atipera.recruiting.ghusers.dto.NotFoundDto;
import com.atipera.recruiting.ghusers.dto.RepoInfoDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubRepoDto;
import com.atipera.recruiting.ghusers.client.GithubApiClient;
import com.atipera.recruiting.ghusers.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final GithubApiClient githubApiClient;

    public UserServiceImpl(GithubApiClient githubApiClient) {
        this.githubApiClient = githubApiClient;
    }

    @Override
    public <T> T getRepositoriesInfoOwnedByUser(String username) {

        GithubRepoResponse repoResponse = githubApiClient.getRepositoriesOwnedByUser(username);
        List<RepoInfoDto> result = new ArrayList<>();
        if (repoResponse instanceof GithubRepoResponse.ReposList reposList) {
            List<GithubRepoDto> noForkedRepos = reposList.items().stream().filter(repo -> !repo.fork()).toList();
            for (GithubRepoDto repo : noForkedRepos) {
                String repositoryName = repo.name();
                String ownerLogin = repo.owner().login();

                List<GithubBranchDto> branchesResponse = githubApiClient.getBranchesForRepository(
                        ownerLogin, repositoryName);
                List<BranchInfoDto> branchInfos = new ArrayList<>();

                for (GithubBranchDto branch : branchesResponse) {
                    branchInfos.add(new BranchInfoDto(branch.name(), branch.commit().sha()));
                }

                result.add(new RepoInfoDto(repositoryName, ownerLogin, branchInfos));
            }
            return (T) result;
        } else if (repoResponse instanceof GithubRepoResponse.NotFound nf) {
            GithubNotFoundDto dto = nf.notFound();
            int status = Integer.parseInt(dto.status());
            String message = String.format("Message: %s, documentation url: %s", dto.message(), dto.documentationUrl());
            return (T) new NotFoundDto(status, message);
        }
        throw new IllegalStateException("Unexpected error occurred.");
    }
}
