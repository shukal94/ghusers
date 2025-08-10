package com.atipera.recruiting.ghusers.controller;

import com.atipera.recruiting.ghusers.dto.NotFoundDto;
import com.atipera.recruiting.ghusers.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/v1/github/users")
public class UsersController {

    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    public ResponseEntity<?> getUserRepos(@PathVariable String username) {
        Object result = userService.getRepositoriesInfoOwnedByUser(username);

        if (result instanceof List<?> repos) {
            return ResponseEntity.ok(repos); // 200 + список
        }
        if (result instanceof NotFoundDto nf) {
            int status = nf.status();
            return ResponseEntity.status(status > 0 ? status : 404).body(nf);
        }
        throw new IllegalStateException("Unexpected result type: " + result.getClass());
    }
}
