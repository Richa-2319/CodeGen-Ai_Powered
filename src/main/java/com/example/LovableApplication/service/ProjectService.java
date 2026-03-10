package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.project.ProjectRequest;
import com.example.LovableApplication.dto.project.ProjectResponse;
import com.example.LovableApplication.dto.project.ProjectSummaryResponse;

import java.util.List;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();

    ProjectSummaryResponse getUserProjectById(Long id);

    ProjectResponse createProject(ProjectRequest request);

    ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);
}

