package kh.edu.istad.m1b02restfulapi.dto;

import lombok.Builder;

@Builder
public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
