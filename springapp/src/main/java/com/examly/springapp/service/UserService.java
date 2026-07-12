package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.dto.UserDto;

public interface UserService {

    UserDto getUserById(Long id);

    List<UserDto> getAllUsers();

    UserDto updateUser(Long id, UserDto userDto);

    void deleteUser(Long id);

}