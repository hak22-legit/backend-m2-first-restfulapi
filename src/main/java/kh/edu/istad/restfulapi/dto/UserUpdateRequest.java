package kh.edu.istad.restfulapi.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
