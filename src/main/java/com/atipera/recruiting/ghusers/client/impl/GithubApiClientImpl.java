package com.atipera.recruiting.ghusers.client.impl;

import com.atipera.recruiting.ghusers.client.GithubApiClient;
import com.atipera.recruiting.ghusers.client.dto.github.*;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubBranchDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubNotFoundDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubRepoDto;
import com.atipera.recruiting.ghusers.configuration.properties.GithubApiProperties;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class GithubApiClientImpl implements GithubApiClient {

    private final RestClient restClient;

    public GithubApiClientImpl(RestClient.Builder builder, GithubApiProperties props) {
        this.restClient = builder
            .baseUrl(props.baseUrl())
            .defaultHeaders(
                httpHeaders -> {
                    httpHeaders.setBearerAuth(props.token());
                    httpHeaders.set("Accept", props.accept());
                })
            .build();
    }

    @Override
    public GithubRepoResponse getRepositoriesOwnedByUser(String username) {
        return restClient.get()
            .uri("/users/{username}/repos", username)
            .exchange((req, res) -> {
                HttpStatusCode sc = res.getStatusCode();

                if (sc.is2xxSuccessful()) {
                    var listType = new ParameterizedTypeReference<java.util.List<GithubRepoDto>>() {};
                    java.util.List<GithubRepoDto> items = res.bodyTo(listType);
                    return new GithubRepoResponse.ReposList(items);
                }
                if (sc.value() == 404) {
                    GithubNotFoundDto nf = res.bodyTo(GithubNotFoundDto.class);
                    return new GithubRepoResponse.NotFound(nf);
                }

                throw new IllegalStateException("Unexpected status: " + sc);
            });
    }

    @Override
    public List<GithubBranchDto> getBranchesForRepository(String username, String repositoryName) {
        return restClient.get()
            .uri("/repos/{username}/{repositoryName}/branches", username, repositoryName)
                .retrieve()
                .body(new ParameterizedTypeReference<List<GithubBranchDto>>() {});
    }
}
