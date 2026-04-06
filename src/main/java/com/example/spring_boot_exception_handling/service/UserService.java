package com.example.spring_boot_exception_handling.service;

import com.example.spring_boot_exception_handling.controller.request.UserRequest;
import com.example.spring_boot_exception_handling.controller.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
    List<UserResponse> getAllUsers();
}
