package kh.edu.istad.restfulapi.mapper;


import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.model.User;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


import org.mapstruct.Mapper;

@Mapper (componentModel = "spring" )

public interface UserMapper {


    UserResponse toUserResponse(User user);


    User fromCreateUserRequest(CreateUserRequest createUserRequest);

}
