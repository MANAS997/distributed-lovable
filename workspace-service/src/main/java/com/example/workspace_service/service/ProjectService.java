package com.example.workspace_service.service;

import com.example.common_lib.enums.ProjectPermission;
import com.example.workspace_service.dto.project.ProjectRequest;
import com.example.workspace_service.dto.project.ProjectResponse;
import com.example.workspace_service.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryResponse> getUserProjects();

    ProjectSummaryResponse getUserProjectById(Long id);

    ProjectResponse createProject(ProjectRequest request);

    ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);
    boolean hasPermission(Long projectId, ProjectPermission permission);
}
