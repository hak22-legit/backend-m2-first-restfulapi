package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse createUser(CreateUserRequest createUserRequest);

    void deleteById(UUID id);
}