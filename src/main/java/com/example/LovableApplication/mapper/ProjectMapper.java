package com.example.LovableApplication.mapper;

import com.example.LovableApplication.dto.project.ProjectResponse;
import com.example.LovableApplication.dto.project.ProjectSummaryResponse;
import com.example.LovableApplication.entity.Project;
import com.example.LovableApplication.enums.ProjectRole;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project, ProjectRole role);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);

}

