package com.atipera.recruiting.ghusers;

import com.atipera.recruiting.ghusers.configuration.properties.GithubApiProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GithubApiProperties.class)
public class GhusersApplication {

	public static void main(String[] args) {
		SpringApplication.run(GhusersApplication.class, args);
	}

}
