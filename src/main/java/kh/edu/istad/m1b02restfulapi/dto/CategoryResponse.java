package kh.edu.istad.m1b02restfulapi.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(
        Integer id,
        String name,
        String icon,
        String product
) {}