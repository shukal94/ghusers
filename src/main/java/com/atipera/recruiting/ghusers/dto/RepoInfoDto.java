package com.atipera.recruiting.ghusers.dto;

import java.util.List;

public record RepoInfoDto(String name, String ownerLogin, List<BranchInfoDto> branches) {
}
