package com.example.LovableApplication.mapper;

import com.example.LovableApplication.dto.project.FileNode;
import com.example.LovableApplication.entity.ProjectFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectFileMapper {

    List<FileNode> toListOfFileNode(List<ProjectFile> projectFileList);
}
