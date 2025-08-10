package com.atipera.recruiting.ghusers.service;


public interface UserService {
    <T> T getRepositoriesInfoOwnedByUser(String username);
}
