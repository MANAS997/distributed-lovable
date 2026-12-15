package com.example.common_lib.dto;

public record FileNode(
        String path
) {

    @Override
    public String toString() {
        return path;
    }
}
//** changes that we are doing in common lib is accessible in other  services because they are in same root directory but in production we need to rebuild common-lib update the version in pom common lib. update the version in pom of other services