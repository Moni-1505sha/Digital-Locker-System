package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Folder;

public interface FolderService {

    Folder saveFolder(Folder folder);

    List<Folder> getAllFolders();

    Folder getFolderById(Long id);

    Folder updateFolder(Long id, Folder folder);

    void deleteFolder(Long id);
}