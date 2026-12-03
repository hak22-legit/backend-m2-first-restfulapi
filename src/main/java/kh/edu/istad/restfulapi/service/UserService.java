package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // your logic code

    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    public List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse createUser(CreateUserRequest createUserRequest);

    void deleteById(UUID id);

    UserResponse updateById(UUID id, UserUpdateRequest request);



}
