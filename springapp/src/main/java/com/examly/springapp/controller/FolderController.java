package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Folder;
import com.examly.springapp.service.FolderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/folders")
@CrossOrigin("*")
@Tag(name = "Folder Controller", description = "APIs for managing folders")
public class FolderController {

    @Autowired
    private FolderService folderService;

    @Operation(summary = "Create folder")
    @PostMapping
    public Folder saveFolder(@RequestBody Folder folder){
        return folderService.saveFolder(folder);
    }

    @GetMapping
    public List<Folder> getAllFolders(){
        return folderService.getAllFolders();
    }

    @GetMapping("/{id}")
    public Optional<Folder> getFolder(@PathVariable Long id){
        return folderService.getFolderById(id);
    }

    @PutMapping("/{id}")
    public Folder updateFolder(@PathVariable Long id,@RequestBody Folder folder){
        return folderService.updateFolder(id,folder);
    }

    @DeleteMapping("/{id}")
    public String deleteFolder(@PathVariable Long id){
        folderService.deleteFolder(id);
        return "Folder Deleted Successfully";
    }

}