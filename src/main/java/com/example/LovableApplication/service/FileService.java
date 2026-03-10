package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.project.FileContentResponse;
import com.example.LovableApplication.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
