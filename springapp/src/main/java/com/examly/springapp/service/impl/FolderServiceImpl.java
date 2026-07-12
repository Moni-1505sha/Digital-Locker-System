package com.examly.springapp.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.dto.FolderDto;
import com.examly.springapp.model.Folder;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.FolderRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.FolderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FolderServiceImpl implements FolderService {


    private final FolderRepository folderRepository;

    private final UserRepository userRepository;



    @Override
    public FolderDto createFolder(FolderDto folderDto, Long ownerId) {


        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));



        Folder folder = new Folder();

        folder.setName(folderDto.getName());

        folder.setCreatedAt(LocalDateTime.now());

        folder.setOwner(owner);



        Folder savedFolder = folderRepository.save(folder);


        return convertToDto(savedFolder);

    }





    @Override
    public List<FolderDto> getFoldersByOwner(Long ownerId) {


        return folderRepository.findByOwnerId(ownerId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

    }





    @Override
    public FolderDto updateFolder(Long id, FolderDto folderDto) {


        Folder folder = folderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Folder not found"));



        folder.setName(folderDto.getName());



        Folder updatedFolder = folderRepository.save(folder);


        return convertToDto(updatedFolder);

    }





    @Override
    public void deleteFolder(Long id) {


        Folder folder = folderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Folder not found"));


        folderRepository.delete(folder);

    }






    private FolderDto convertToDto(Folder folder) {


        FolderDto dto = new FolderDto();


        dto.setId(folder.getId());

        dto.setName(folder.getName());


        return dto;

    }

}