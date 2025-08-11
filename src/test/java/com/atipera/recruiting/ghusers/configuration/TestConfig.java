package com.atipera.recruiting.ghusers.configuration;

import com.atipera.recruiting.ghusers.client.GithubApiClient;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestConfig {
    @Bean
    public GithubApiClient githubApiClient() {
        return Mockito.mock(GithubApiClient.class);
    }
}
