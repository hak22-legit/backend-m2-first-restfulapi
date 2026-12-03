
package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.mapper.UserMapper;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import kh.edu.istad.restfulapi.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAll() {

        return userRepository.selectAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {

        User user = userRepository.selectById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        return userMapper.mapUserToUserResponse(user);
    }

    @Override
    public UserResponse createUser(CreateUserRequest createUserRequest) {

        // 1. Convert DTO to Entity
        User user = userMapper
                .mapUserCreateRequestToUser(createUserRequest);

        // 2. Save Entity into Database
        User savedUser = userRepository.save(user);

        // 3. Convert Entity to Response DTO
        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public void deleteById(UUID id) {

        // 1. Check whether user exists
        userRepository.selectById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        // 2. Delete user from Database
        userRepository.deleteById(id);
    }
}
