package kh.edu.istad.m1b02restfulapi.dto;

import lombok.Builder;

import java.util.UUID;
@Builder
public record UserRespone(
        UUID id,
        String fullName,
        Boolean isActive
) {
}
