package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.dto.FolderDto;
import com.examly.springapp.service.FolderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/folders")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FolderController {

    private final FolderService folderService;

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<FolderDto>> getFoldersByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(folderService.getFoldersByOwner(ownerId));
    }

    @PostMapping("/owner/{ownerId}")
    public ResponseEntity<FolderDto> createFolder(@RequestBody FolderDto folderDto,@PathVariable Long ownerId) {
        return new ResponseEntity<>(folderService.createFolder(folderDto, ownerId),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FolderDto> updateFolder(@PathVariable Long id,@RequestBody FolderDto folderDto) {
        return ResponseEntity.ok(folderService.updateFolder(id, folderDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFolder(@PathVariable Long id) {
        folderService.deleteFolder(id);
        return ResponseEntity.ok("Folder deleted successfully");
    }
}