package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.dto.FolderDto;

public interface FolderService {

    FolderDto createFolder(FolderDto folderDto, Long ownerId);

    List<FolderDto> getFoldersByOwner(Long ownerId);

    FolderDto updateFolder(Long id, FolderDto folderDto);

    void deleteFolder(Long id);

}