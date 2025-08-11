package com.atipera.recruiting.ghusers;


import com.atipera.recruiting.ghusers.client.GithubApiClient;
import com.atipera.recruiting.ghusers.client.dto.github.GithubRepoResponse;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubBranchCommitDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubBranchDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubRepoDto;
import com.atipera.recruiting.ghusers.client.dto.github.internal.GithubRepoOwnerDto;
import com.atipera.recruiting.ghusers.dto.RepoInfoDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserControllerIT {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private GithubApiClient githubApiClient;

	@TestConfiguration
	static class TestConfig {
		@Bean
		public GithubApiClient githubApiClient() {
			return Mockito.mock(GithubApiClient.class);
		}
	}

	@BeforeEach
	void setup() {
		when(githubApiClient.getRepositoriesOwnedByUser("octocat"))
				.thenReturn(new GithubRepoResponse.ReposList(List.of(
						new GithubRepoDto(
								"test-repo",
								false,
								new GithubRepoOwnerDto("octocat")
						)
				)));

		when(githubApiClient.getBranchesForRepository("octocat", "test-repo"))
				.thenReturn(List.of(
						new GithubBranchDto("main", new GithubBranchCommitDto("sha123"))
				));
	}

	@Test
	void getUserRepos_returns200_withRepoList() {
		ResponseEntity<RepoInfoDto[]> resp =
				restTemplate.getForEntity("/api/v1/github/users/{username}", RepoInfoDto[].class, "octocat");

		assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(resp.getBody()).isNotNull();
		assertThat(resp.getBody()).hasSize(1);

		RepoInfoDto item = resp.getBody()[0];
		assertThat(item.name()).isEqualTo("test-repo");
		assertThat(item.ownerLogin()).isEqualTo("octocat");
		assertThat(item.branches()).hasSize(1);
		assertThat(item.branches().get(0).name()).isEqualTo("main");
		assertThat(item.branches().get(0).latestCommitSha()).isEqualTo("sha123");
	}
}
