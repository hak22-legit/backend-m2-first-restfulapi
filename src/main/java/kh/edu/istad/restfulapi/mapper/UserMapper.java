package kh.edu.istad.restfulapi.mapper;

import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(
            target = "id",
            expression = "java(java.util.UUID.randomUUID())"
    )
    @Mapping(target = "isActive", constant = "true")
    User mapUserCreateRequestToUser(
            CreateUserRequest createUserRequest
    );

    UserResponse mapUserToUserResponse(User user);
}