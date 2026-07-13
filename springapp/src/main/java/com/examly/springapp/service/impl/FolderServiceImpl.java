package com.examly.springapp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.exception.FolderNotFoundException;
import com.examly.springapp.model.Folder;
import com.examly.springapp.repository.FolderRepository;
import com.examly.springapp.service.FolderService;

@Service
public class FolderServiceImpl implements FolderService {

    private final FolderRepository folderRepository;

    public FolderServiceImpl(FolderRepository folderRepository) {
        this.folderRepository = folderRepository;
    }

    @Override
    public Folder saveFolder(Folder folder) {
        return folderRepository.save(folder);
    }

    @Override
    public List<Folder> getAllFolders() {
        return folderRepository.findAll();
    }

    @Override
    public Folder getFolderById(Long id) {

        return folderRepository.findById(id)
            .orElseThrow(() ->
                    new FolderNotFoundException("Folder not found with id : " + id));
    }

    @Override
    public Folder updateFolder(Long id, Folder folder) {
        folder.setId(id);
        return folderRepository.save(folder);
    }

    @Override
    public void deleteFolder(Long id) {
        folderRepository.deleteById(id);
    }
}