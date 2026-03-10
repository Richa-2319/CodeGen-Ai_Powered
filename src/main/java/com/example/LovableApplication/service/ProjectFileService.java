package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.project.FileContentResponse;
import com.example.LovableApplication.dto.project.FileTreeResponse;

public interface ProjectFileService {
    FileTreeResponse getFileTree(Long projectId);

    FileContentResponse getFileContent(Long projectId, String path);

    void saveFile(Long projectId, String filePath, String fileContent);
}

